package com.tetra.comm.hl7.model;

import ca.uhn.hl7v2.validation.impl.ValidationContextImpl;
import ca.uhn.hl7v2.model.Message;
import ca.uhn.hl7v2.validation.MessageRule;
import ca.uhn.hl7v2.validation.ValidationException;
import ca.uhn.hl7v2.validation.impl.NoValidation;

public class CustomValidationContext extends NoValidation {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected MessageRule[] getMessageRules() {
        return new MessageRule[] {
            new MessageRule() {
                public ValidationException[] apply(String msg) {
                    // MSH 세그먼트의 유효성 검사를 무시
                    if (msg.startsWith("MSH")) {
                        return new ValidationException[0];
                    }
                    return new ValidationException[0]; // 기본적으로 다른 유효성 검사도 비활성화
                }

                @Override
                public String getDescription() {
                    return "Custom MSH validation rule";
                }

				@Override
				public String getSectionReference() {
					// TODO Auto-generated method stub
					return null;
				}

				@Override
				public ValidationException[] apply(Message value) {
					// TODO Auto-generated method stub
					return null;
				}

				@Override
				public ValidationException[] test(Message msg) {
					// TODO Auto-generated method stub
					return null;
				}
            }
        };
    }
}
