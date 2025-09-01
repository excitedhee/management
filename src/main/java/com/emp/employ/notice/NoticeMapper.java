package com.emp.employ.notice;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NoticeMapper {
	List<NoticeDTO> getNoticeList(int department_id);
	
	void noticeInsert(NoticeDTO notice);
}
