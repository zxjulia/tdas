package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * every card type translate number
 * @author ：zengxx
 * @date ：Created in 2021/11/16 16:31
 * @description：every card type translate number
 * @modified By：
 * @version: $
 */
@Data
public class CardTradeVo {

		/**
		 * swip card count
		 */
		Long swipCount;

		/**
		 * contact card count
		 */
		Long contactCount;

		/**
		 * contactless card count
		 */
		Long contactLessCount;


		/**
		 * device use traffic
		 */
		Long traffic;

}
