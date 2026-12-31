package com.karth.moneyManager.Services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.karth.moneyManager.Dto.CategoryDto;
import com.karth.moneyManager.Entity.CategoryEntity;
import com.karth.moneyManager.Entity.ProfileEntity;
import com.karth.moneyManager.Repos.CategoryRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {

	private final CategoryRepo cr;
	private final ProfileService ps;
	
	public CategoryDto saveCategory(CategoryDto dto) {
		ProfileEntity pe= ps.getCurrentProfile();
		if(cr.existsByNameAndProfileId(dto.getName(), pe.getId()))
		{
			 throw new RuntimeException("Category with the name is already Exist!!");
		}
		CategoryEntity ce=toentity(dto, pe);
		cr.save(ce);
		
		return toDto(ce);
		
	}
	
	
	
	private CategoryEntity toentity(CategoryDto cdto,ProfileEntity pentity) {
		return CategoryEntity.builder()
				.name(cdto.getName())
				.icon(cdto.getIcon())
				.profile(pentity)
				.type(cdto.getType())
				.build();
	}
	
	private CategoryDto toDto(CategoryEntity ce) {
		return CategoryDto.builder()
				.id(ce.getId())
				.name(ce.getName())
				.profileId(ce.getProfile()!=null?ce.getProfile().getId():null)
				.type(ce.getType())
				.icon(ce.getIcon())
				.createAt(ce.getCreateAt())
				.updateAt(ce.getUpdateAt())
				.build();
	}
	
	//get categories by a current user;
	public List<CategoryDto> getCategories(){
		ProfileEntity currentProfile=ps.getCurrentProfile();
		List<CategoryEntity> categories=cr.findByProfileId(currentProfile.getId());
		return categories.stream()
				.map(this::toDto)
				.collect(Collectors.toList());
	}
	
	//get all cates by type for currentuser 
    public List<CategoryDto> getCatesByType(String type){
    	ProfileEntity currentProfile=ps.getCurrentProfile();
    	List<CategoryEntity> cates=cr.findByTypeAndProfileId(type, currentProfile.getId());
    	
    	
        return cates.stream()
        		.map(this::toDto)
        		.collect(Collectors.toList());
    
    }
    
    public CategoryDto updateCate(Long cateId,CategoryDto dto) {
    	ProfileEntity currentProfile=ps.getCurrentProfile();
    	
    	CategoryEntity existcate=cr.findByIdAndProfileId(cateId, currentProfile.getId())
    	.orElseThrow(()->new RuntimeException("Category is not found or not accessable"));
    	existcate.setName(dto.getName());
    	existcate.setIcon(dto.getIcon());
    	existcate.setType(dto.getType());
    	cr.save(existcate);
    	return toDto(existcate);
    }
	
	
}
