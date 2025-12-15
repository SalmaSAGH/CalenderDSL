package org.example.calendar.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.example.calendar.services.CalendarDSLGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalCalendarDSLParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_STRING", "RULE_INT", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'calendar'", "'{'", "'}'", "'event'", "'start'", "'end'", "'location'", "'organizer'", "'categories'", "','", "'participants'", "'recurrence'", "'reminders'", "'category'", "'participant'", "'email'", "'address'", "'every'", "'until'", "'reminder'", "'min'", "'-'", "'T'", "':'", "'daily'", "'weekly'", "'monthly'"
    };
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__37=37;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__34=34;
    public static final int T__13=13;
    public static final int T__35=35;
    public static final int T__14=14;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=6;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalCalendarDSLParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalCalendarDSLParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalCalendarDSLParser.tokenNames; }
    public String getGrammarFileName() { return "InternalCalendarDSL.g"; }



     	private CalendarDSLGrammarAccess grammarAccess;

        public InternalCalendarDSLParser(TokenStream input, CalendarDSLGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "CalendarModel";
       	}

       	@Override
       	protected CalendarDSLGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleCalendarModel"
    // InternalCalendarDSL.g:65:1: entryRuleCalendarModel returns [EObject current=null] : iv_ruleCalendarModel= ruleCalendarModel EOF ;
    public final EObject entryRuleCalendarModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCalendarModel = null;


        try {
            // InternalCalendarDSL.g:65:54: (iv_ruleCalendarModel= ruleCalendarModel EOF )
            // InternalCalendarDSL.g:66:2: iv_ruleCalendarModel= ruleCalendarModel EOF
            {
             newCompositeNode(grammarAccess.getCalendarModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCalendarModel=ruleCalendarModel();

            state._fsp--;

             current =iv_ruleCalendarModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCalendarModel"


    // $ANTLR start "ruleCalendarModel"
    // InternalCalendarDSL.g:72:1: ruleCalendarModel returns [EObject current=null] : ( (lv_elements_0_0= ruleElement ) )* ;
    public final EObject ruleCalendarModel() throws RecognitionException {
        EObject current = null;

        EObject lv_elements_0_0 = null;



        	enterRule();

        try {
            // InternalCalendarDSL.g:78:2: ( ( (lv_elements_0_0= ruleElement ) )* )
            // InternalCalendarDSL.g:79:2: ( (lv_elements_0_0= ruleElement ) )*
            {
            // InternalCalendarDSL.g:79:2: ( (lv_elements_0_0= ruleElement ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==11||(LA1_0>=24 && LA1_0<=25)) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalCalendarDSL.g:80:3: (lv_elements_0_0= ruleElement )
            	    {
            	    // InternalCalendarDSL.g:80:3: (lv_elements_0_0= ruleElement )
            	    // InternalCalendarDSL.g:81:4: lv_elements_0_0= ruleElement
            	    {

            	    				newCompositeNode(grammarAccess.getCalendarModelAccess().getElementsElementParserRuleCall_0());
            	    			
            	    pushFollow(FOLLOW_3);
            	    lv_elements_0_0=ruleElement();

            	    state._fsp--;


            	    				if (current==null) {
            	    					current = createModelElementForParent(grammarAccess.getCalendarModelRule());
            	    				}
            	    				add(
            	    					current,
            	    					"elements",
            	    					lv_elements_0_0,
            	    					"org.example.calendar.CalendarDSL.Element");
            	    				afterParserOrEnumRuleCall();
            	    			

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCalendarModel"


    // $ANTLR start "entryRuleElement"
    // InternalCalendarDSL.g:101:1: entryRuleElement returns [EObject current=null] : iv_ruleElement= ruleElement EOF ;
    public final EObject entryRuleElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleElement = null;


        try {
            // InternalCalendarDSL.g:101:48: (iv_ruleElement= ruleElement EOF )
            // InternalCalendarDSL.g:102:2: iv_ruleElement= ruleElement EOF
            {
             newCompositeNode(grammarAccess.getElementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleElement=ruleElement();

            state._fsp--;

             current =iv_ruleElement; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleElement"


    // $ANTLR start "ruleElement"
    // InternalCalendarDSL.g:108:1: ruleElement returns [EObject current=null] : (this_Calendar_0= ruleCalendar | this_Category_1= ruleCategory | this_Participant_2= ruleParticipant ) ;
    public final EObject ruleElement() throws RecognitionException {
        EObject current = null;

        EObject this_Calendar_0 = null;

        EObject this_Category_1 = null;

        EObject this_Participant_2 = null;



        	enterRule();

        try {
            // InternalCalendarDSL.g:114:2: ( (this_Calendar_0= ruleCalendar | this_Category_1= ruleCategory | this_Participant_2= ruleParticipant ) )
            // InternalCalendarDSL.g:115:2: (this_Calendar_0= ruleCalendar | this_Category_1= ruleCategory | this_Participant_2= ruleParticipant )
            {
            // InternalCalendarDSL.g:115:2: (this_Calendar_0= ruleCalendar | this_Category_1= ruleCategory | this_Participant_2= ruleParticipant )
            int alt2=3;
            switch ( input.LA(1) ) {
            case 11:
                {
                alt2=1;
                }
                break;
            case 24:
                {
                alt2=2;
                }
                break;
            case 25:
                {
                alt2=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalCalendarDSL.g:116:3: this_Calendar_0= ruleCalendar
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCalendarParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Calendar_0=ruleCalendar();

                    state._fsp--;


                    			current = this_Calendar_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalCalendarDSL.g:125:3: this_Category_1= ruleCategory
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCategoryParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Category_1=ruleCategory();

                    state._fsp--;


                    			current = this_Category_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalCalendarDSL.g:134:3: this_Participant_2= ruleParticipant
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getParticipantParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_Participant_2=ruleParticipant();

                    state._fsp--;


                    			current = this_Participant_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleElement"


    // $ANTLR start "entryRuleCalendar"
    // InternalCalendarDSL.g:146:1: entryRuleCalendar returns [EObject current=null] : iv_ruleCalendar= ruleCalendar EOF ;
    public final EObject entryRuleCalendar() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCalendar = null;


        try {
            // InternalCalendarDSL.g:146:49: (iv_ruleCalendar= ruleCalendar EOF )
            // InternalCalendarDSL.g:147:2: iv_ruleCalendar= ruleCalendar EOF
            {
             newCompositeNode(grammarAccess.getCalendarRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCalendar=ruleCalendar();

            state._fsp--;

             current =iv_ruleCalendar; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCalendar"


    // $ANTLR start "ruleCalendar"
    // InternalCalendarDSL.g:153:1: ruleCalendar returns [EObject current=null] : (otherlv_0= 'calendar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_events_3_0= ruleEvent ) )* otherlv_4= '}' ) ;
    public final EObject ruleCalendar() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_events_3_0 = null;



        	enterRule();

        try {
            // InternalCalendarDSL.g:159:2: ( (otherlv_0= 'calendar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_events_3_0= ruleEvent ) )* otherlv_4= '}' ) )
            // InternalCalendarDSL.g:160:2: (otherlv_0= 'calendar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_events_3_0= ruleEvent ) )* otherlv_4= '}' )
            {
            // InternalCalendarDSL.g:160:2: (otherlv_0= 'calendar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_events_3_0= ruleEvent ) )* otherlv_4= '}' )
            // InternalCalendarDSL.g:161:3: otherlv_0= 'calendar' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' ( (lv_events_3_0= ruleEvent ) )* otherlv_4= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCalendarAccess().getCalendarKeyword_0());
            		
            // InternalCalendarDSL.g:165:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalCalendarDSL.g:166:4: (lv_name_1_0= RULE_ID )
            {
            // InternalCalendarDSL.g:166:4: (lv_name_1_0= RULE_ID )
            // InternalCalendarDSL.g:167:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCalendarAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCalendarRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getCalendarAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalCalendarDSL.g:187:3: ( (lv_events_3_0= ruleEvent ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==14) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalCalendarDSL.g:188:4: (lv_events_3_0= ruleEvent )
            	    {
            	    // InternalCalendarDSL.g:188:4: (lv_events_3_0= ruleEvent )
            	    // InternalCalendarDSL.g:189:5: lv_events_3_0= ruleEvent
            	    {

            	    					newCompositeNode(grammarAccess.getCalendarAccess().getEventsEventParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_events_3_0=ruleEvent();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCalendarRule());
            	    					}
            	    					add(
            	    						current,
            	    						"events",
            	    						lv_events_3_0,
            	    						"org.example.calendar.CalendarDSL.Event");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            otherlv_4=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getCalendarAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCalendar"


    // $ANTLR start "entryRuleEvent"
    // InternalCalendarDSL.g:214:1: entryRuleEvent returns [EObject current=null] : iv_ruleEvent= ruleEvent EOF ;
    public final EObject entryRuleEvent() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleEvent = null;


        try {
            // InternalCalendarDSL.g:214:46: (iv_ruleEvent= ruleEvent EOF )
            // InternalCalendarDSL.g:215:2: iv_ruleEvent= ruleEvent EOF
            {
             newCompositeNode(grammarAccess.getEventRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEvent=ruleEvent();

            state._fsp--;

             current =iv_ruleEvent; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEvent"


    // $ANTLR start "ruleEvent"
    // InternalCalendarDSL.g:221:1: ruleEvent returns [EObject current=null] : (otherlv_0= 'event' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_startDate_4_0= ruleDateTime ) ) otherlv_5= 'end' ( (lv_endDate_6_0= ruleDateTime ) ) (otherlv_7= 'location' ( (lv_location_8_0= ruleLocation ) ) )? (otherlv_9= 'organizer' ( (otherlv_10= RULE_ID ) ) )? (otherlv_11= 'categories' ( (otherlv_12= RULE_ID ) ) (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )* )? (otherlv_15= 'participants' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? (otherlv_19= 'recurrence' ( (lv_recurrence_20_0= ruleRecurrenceRule ) ) )? (otherlv_21= 'reminders' ( (lv_reminders_22_0= ruleReminder ) ) (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )* )? otherlv_25= '}' ) ;
    public final EObject ruleEvent() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_13=null;
        Token otherlv_14=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        Token otherlv_17=null;
        Token otherlv_18=null;
        Token otherlv_19=null;
        Token otherlv_21=null;
        Token otherlv_23=null;
        Token otherlv_25=null;
        AntlrDatatypeRuleToken lv_startDate_4_0 = null;

        AntlrDatatypeRuleToken lv_endDate_6_0 = null;

        EObject lv_location_8_0 = null;

        EObject lv_recurrence_20_0 = null;

        EObject lv_reminders_22_0 = null;

        EObject lv_reminders_24_0 = null;



        	enterRule();

        try {
            // InternalCalendarDSL.g:227:2: ( (otherlv_0= 'event' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_startDate_4_0= ruleDateTime ) ) otherlv_5= 'end' ( (lv_endDate_6_0= ruleDateTime ) ) (otherlv_7= 'location' ( (lv_location_8_0= ruleLocation ) ) )? (otherlv_9= 'organizer' ( (otherlv_10= RULE_ID ) ) )? (otherlv_11= 'categories' ( (otherlv_12= RULE_ID ) ) (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )* )? (otherlv_15= 'participants' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? (otherlv_19= 'recurrence' ( (lv_recurrence_20_0= ruleRecurrenceRule ) ) )? (otherlv_21= 'reminders' ( (lv_reminders_22_0= ruleReminder ) ) (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )* )? otherlv_25= '}' ) )
            // InternalCalendarDSL.g:228:2: (otherlv_0= 'event' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_startDate_4_0= ruleDateTime ) ) otherlv_5= 'end' ( (lv_endDate_6_0= ruleDateTime ) ) (otherlv_7= 'location' ( (lv_location_8_0= ruleLocation ) ) )? (otherlv_9= 'organizer' ( (otherlv_10= RULE_ID ) ) )? (otherlv_11= 'categories' ( (otherlv_12= RULE_ID ) ) (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )* )? (otherlv_15= 'participants' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? (otherlv_19= 'recurrence' ( (lv_recurrence_20_0= ruleRecurrenceRule ) ) )? (otherlv_21= 'reminders' ( (lv_reminders_22_0= ruleReminder ) ) (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )* )? otherlv_25= '}' )
            {
            // InternalCalendarDSL.g:228:2: (otherlv_0= 'event' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_startDate_4_0= ruleDateTime ) ) otherlv_5= 'end' ( (lv_endDate_6_0= ruleDateTime ) ) (otherlv_7= 'location' ( (lv_location_8_0= ruleLocation ) ) )? (otherlv_9= 'organizer' ( (otherlv_10= RULE_ID ) ) )? (otherlv_11= 'categories' ( (otherlv_12= RULE_ID ) ) (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )* )? (otherlv_15= 'participants' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? (otherlv_19= 'recurrence' ( (lv_recurrence_20_0= ruleRecurrenceRule ) ) )? (otherlv_21= 'reminders' ( (lv_reminders_22_0= ruleReminder ) ) (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )* )? otherlv_25= '}' )
            // InternalCalendarDSL.g:229:3: otherlv_0= 'event' ( (lv_name_1_0= RULE_STRING ) ) otherlv_2= '{' otherlv_3= 'start' ( (lv_startDate_4_0= ruleDateTime ) ) otherlv_5= 'end' ( (lv_endDate_6_0= ruleDateTime ) ) (otherlv_7= 'location' ( (lv_location_8_0= ruleLocation ) ) )? (otherlv_9= 'organizer' ( (otherlv_10= RULE_ID ) ) )? (otherlv_11= 'categories' ( (otherlv_12= RULE_ID ) ) (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )* )? (otherlv_15= 'participants' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? (otherlv_19= 'recurrence' ( (lv_recurrence_20_0= ruleRecurrenceRule ) ) )? (otherlv_21= 'reminders' ( (lv_reminders_22_0= ruleReminder ) ) (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )* )? otherlv_25= '}'
            {
            otherlv_0=(Token)match(input,14,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getEventAccess().getEventKeyword_0());
            		
            // InternalCalendarDSL.g:233:3: ( (lv_name_1_0= RULE_STRING ) )
            // InternalCalendarDSL.g:234:4: (lv_name_1_0= RULE_STRING )
            {
            // InternalCalendarDSL.g:234:4: (lv_name_1_0= RULE_STRING )
            // InternalCalendarDSL.g:235:5: lv_name_1_0= RULE_STRING
            {
            lv_name_1_0=(Token)match(input,RULE_STRING,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getEventAccess().getNameSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getEventRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_8); 

            			newLeafNode(otherlv_2, grammarAccess.getEventAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,15,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getEventAccess().getStartKeyword_3());
            		
            // InternalCalendarDSL.g:259:3: ( (lv_startDate_4_0= ruleDateTime ) )
            // InternalCalendarDSL.g:260:4: (lv_startDate_4_0= ruleDateTime )
            {
            // InternalCalendarDSL.g:260:4: (lv_startDate_4_0= ruleDateTime )
            // InternalCalendarDSL.g:261:5: lv_startDate_4_0= ruleDateTime
            {

            					newCompositeNode(grammarAccess.getEventAccess().getStartDateDateTimeParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_10);
            lv_startDate_4_0=ruleDateTime();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEventRule());
            					}
            					set(
            						current,
            						"startDate",
            						lv_startDate_4_0,
            						"org.example.calendar.CalendarDSL.DateTime");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,16,FOLLOW_9); 

            			newLeafNode(otherlv_5, grammarAccess.getEventAccess().getEndKeyword_5());
            		
            // InternalCalendarDSL.g:282:3: ( (lv_endDate_6_0= ruleDateTime ) )
            // InternalCalendarDSL.g:283:4: (lv_endDate_6_0= ruleDateTime )
            {
            // InternalCalendarDSL.g:283:4: (lv_endDate_6_0= ruleDateTime )
            // InternalCalendarDSL.g:284:5: lv_endDate_6_0= ruleDateTime
            {

            					newCompositeNode(grammarAccess.getEventAccess().getEndDateDateTimeParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_11);
            lv_endDate_6_0=ruleDateTime();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getEventRule());
            					}
            					set(
            						current,
            						"endDate",
            						lv_endDate_6_0,
            						"org.example.calendar.CalendarDSL.DateTime");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalCalendarDSL.g:301:3: (otherlv_7= 'location' ( (lv_location_8_0= ruleLocation ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==17) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalCalendarDSL.g:302:4: otherlv_7= 'location' ( (lv_location_8_0= ruleLocation ) )
                    {
                    otherlv_7=(Token)match(input,17,FOLLOW_12); 

                    				newLeafNode(otherlv_7, grammarAccess.getEventAccess().getLocationKeyword_7_0());
                    			
                    // InternalCalendarDSL.g:306:4: ( (lv_location_8_0= ruleLocation ) )
                    // InternalCalendarDSL.g:307:5: (lv_location_8_0= ruleLocation )
                    {
                    // InternalCalendarDSL.g:307:5: (lv_location_8_0= ruleLocation )
                    // InternalCalendarDSL.g:308:6: lv_location_8_0= ruleLocation
                    {

                    						newCompositeNode(grammarAccess.getEventAccess().getLocationLocationParserRuleCall_7_1_0());
                    					
                    pushFollow(FOLLOW_13);
                    lv_location_8_0=ruleLocation();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEventRule());
                    						}
                    						set(
                    							current,
                    							"location",
                    							lv_location_8_0,
                    							"org.example.calendar.CalendarDSL.Location");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalCalendarDSL.g:326:3: (otherlv_9= 'organizer' ( (otherlv_10= RULE_ID ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==18) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalCalendarDSL.g:327:4: otherlv_9= 'organizer' ( (otherlv_10= RULE_ID ) )
                    {
                    otherlv_9=(Token)match(input,18,FOLLOW_4); 

                    				newLeafNode(otherlv_9, grammarAccess.getEventAccess().getOrganizerKeyword_8_0());
                    			
                    // InternalCalendarDSL.g:331:4: ( (otherlv_10= RULE_ID ) )
                    // InternalCalendarDSL.g:332:5: (otherlv_10= RULE_ID )
                    {
                    // InternalCalendarDSL.g:332:5: (otherlv_10= RULE_ID )
                    // InternalCalendarDSL.g:333:6: otherlv_10= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getEventRule());
                    						}
                    					
                    otherlv_10=(Token)match(input,RULE_ID,FOLLOW_14); 

                    						newLeafNode(otherlv_10, grammarAccess.getEventAccess().getOrganizerParticipantCrossReference_8_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalCalendarDSL.g:345:3: (otherlv_11= 'categories' ( (otherlv_12= RULE_ID ) ) (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )* )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==19) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalCalendarDSL.g:346:4: otherlv_11= 'categories' ( (otherlv_12= RULE_ID ) ) (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )*
                    {
                    otherlv_11=(Token)match(input,19,FOLLOW_4); 

                    				newLeafNode(otherlv_11, grammarAccess.getEventAccess().getCategoriesKeyword_9_0());
                    			
                    // InternalCalendarDSL.g:350:4: ( (otherlv_12= RULE_ID ) )
                    // InternalCalendarDSL.g:351:5: (otherlv_12= RULE_ID )
                    {
                    // InternalCalendarDSL.g:351:5: (otherlv_12= RULE_ID )
                    // InternalCalendarDSL.g:352:6: otherlv_12= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getEventRule());
                    						}
                    					
                    otherlv_12=(Token)match(input,RULE_ID,FOLLOW_15); 

                    						newLeafNode(otherlv_12, grammarAccess.getEventAccess().getCategoriesCategoryCrossReference_9_1_0());
                    					

                    }


                    }

                    // InternalCalendarDSL.g:363:4: (otherlv_13= ',' ( (otherlv_14= RULE_ID ) ) )*
                    loop6:
                    do {
                        int alt6=2;
                        int LA6_0 = input.LA(1);

                        if ( (LA6_0==20) ) {
                            alt6=1;
                        }


                        switch (alt6) {
                    	case 1 :
                    	    // InternalCalendarDSL.g:364:5: otherlv_13= ',' ( (otherlv_14= RULE_ID ) )
                    	    {
                    	    otherlv_13=(Token)match(input,20,FOLLOW_4); 

                    	    					newLeafNode(otherlv_13, grammarAccess.getEventAccess().getCommaKeyword_9_2_0());
                    	    				
                    	    // InternalCalendarDSL.g:368:5: ( (otherlv_14= RULE_ID ) )
                    	    // InternalCalendarDSL.g:369:6: (otherlv_14= RULE_ID )
                    	    {
                    	    // InternalCalendarDSL.g:369:6: (otherlv_14= RULE_ID )
                    	    // InternalCalendarDSL.g:370:7: otherlv_14= RULE_ID
                    	    {

                    	    							if (current==null) {
                    	    								current = createModelElement(grammarAccess.getEventRule());
                    	    							}
                    	    						
                    	    otherlv_14=(Token)match(input,RULE_ID,FOLLOW_15); 

                    	    							newLeafNode(otherlv_14, grammarAccess.getEventAccess().getCategoriesCategoryCrossReference_9_2_1_0());
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop6;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalCalendarDSL.g:383:3: (otherlv_15= 'participants' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==21) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalCalendarDSL.g:384:4: otherlv_15= 'participants' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )*
                    {
                    otherlv_15=(Token)match(input,21,FOLLOW_4); 

                    				newLeafNode(otherlv_15, grammarAccess.getEventAccess().getParticipantsKeyword_10_0());
                    			
                    // InternalCalendarDSL.g:388:4: ( (otherlv_16= RULE_ID ) )
                    // InternalCalendarDSL.g:389:5: (otherlv_16= RULE_ID )
                    {
                    // InternalCalendarDSL.g:389:5: (otherlv_16= RULE_ID )
                    // InternalCalendarDSL.g:390:6: otherlv_16= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getEventRule());
                    						}
                    					
                    otherlv_16=(Token)match(input,RULE_ID,FOLLOW_16); 

                    						newLeafNode(otherlv_16, grammarAccess.getEventAccess().getParticipantsParticipantCrossReference_10_1_0());
                    					

                    }


                    }

                    // InternalCalendarDSL.g:401:4: (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )*
                    loop8:
                    do {
                        int alt8=2;
                        int LA8_0 = input.LA(1);

                        if ( (LA8_0==20) ) {
                            alt8=1;
                        }


                        switch (alt8) {
                    	case 1 :
                    	    // InternalCalendarDSL.g:402:5: otherlv_17= ',' ( (otherlv_18= RULE_ID ) )
                    	    {
                    	    otherlv_17=(Token)match(input,20,FOLLOW_4); 

                    	    					newLeafNode(otherlv_17, grammarAccess.getEventAccess().getCommaKeyword_10_2_0());
                    	    				
                    	    // InternalCalendarDSL.g:406:5: ( (otherlv_18= RULE_ID ) )
                    	    // InternalCalendarDSL.g:407:6: (otherlv_18= RULE_ID )
                    	    {
                    	    // InternalCalendarDSL.g:407:6: (otherlv_18= RULE_ID )
                    	    // InternalCalendarDSL.g:408:7: otherlv_18= RULE_ID
                    	    {

                    	    							if (current==null) {
                    	    								current = createModelElement(grammarAccess.getEventRule());
                    	    							}
                    	    						
                    	    otherlv_18=(Token)match(input,RULE_ID,FOLLOW_16); 

                    	    							newLeafNode(otherlv_18, grammarAccess.getEventAccess().getParticipantsParticipantCrossReference_10_2_1_0());
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop8;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalCalendarDSL.g:421:3: (otherlv_19= 'recurrence' ( (lv_recurrence_20_0= ruleRecurrenceRule ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==22) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalCalendarDSL.g:422:4: otherlv_19= 'recurrence' ( (lv_recurrence_20_0= ruleRecurrenceRule ) )
                    {
                    otherlv_19=(Token)match(input,22,FOLLOW_17); 

                    				newLeafNode(otherlv_19, grammarAccess.getEventAccess().getRecurrenceKeyword_11_0());
                    			
                    // InternalCalendarDSL.g:426:4: ( (lv_recurrence_20_0= ruleRecurrenceRule ) )
                    // InternalCalendarDSL.g:427:5: (lv_recurrence_20_0= ruleRecurrenceRule )
                    {
                    // InternalCalendarDSL.g:427:5: (lv_recurrence_20_0= ruleRecurrenceRule )
                    // InternalCalendarDSL.g:428:6: lv_recurrence_20_0= ruleRecurrenceRule
                    {

                    						newCompositeNode(grammarAccess.getEventAccess().getRecurrenceRecurrenceRuleParserRuleCall_11_1_0());
                    					
                    pushFollow(FOLLOW_18);
                    lv_recurrence_20_0=ruleRecurrenceRule();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEventRule());
                    						}
                    						set(
                    							current,
                    							"recurrence",
                    							lv_recurrence_20_0,
                    							"org.example.calendar.CalendarDSL.RecurrenceRule");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalCalendarDSL.g:446:3: (otherlv_21= 'reminders' ( (lv_reminders_22_0= ruleReminder ) ) (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )* )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==23) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalCalendarDSL.g:447:4: otherlv_21= 'reminders' ( (lv_reminders_22_0= ruleReminder ) ) (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )*
                    {
                    otherlv_21=(Token)match(input,23,FOLLOW_19); 

                    				newLeafNode(otherlv_21, grammarAccess.getEventAccess().getRemindersKeyword_12_0());
                    			
                    // InternalCalendarDSL.g:451:4: ( (lv_reminders_22_0= ruleReminder ) )
                    // InternalCalendarDSL.g:452:5: (lv_reminders_22_0= ruleReminder )
                    {
                    // InternalCalendarDSL.g:452:5: (lv_reminders_22_0= ruleReminder )
                    // InternalCalendarDSL.g:453:6: lv_reminders_22_0= ruleReminder
                    {

                    						newCompositeNode(grammarAccess.getEventAccess().getRemindersReminderParserRuleCall_12_1_0());
                    					
                    pushFollow(FOLLOW_20);
                    lv_reminders_22_0=ruleReminder();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getEventRule());
                    						}
                    						add(
                    							current,
                    							"reminders",
                    							lv_reminders_22_0,
                    							"org.example.calendar.CalendarDSL.Reminder");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    // InternalCalendarDSL.g:470:4: (otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) ) )*
                    loop11:
                    do {
                        int alt11=2;
                        int LA11_0 = input.LA(1);

                        if ( (LA11_0==20) ) {
                            alt11=1;
                        }


                        switch (alt11) {
                    	case 1 :
                    	    // InternalCalendarDSL.g:471:5: otherlv_23= ',' ( (lv_reminders_24_0= ruleReminder ) )
                    	    {
                    	    otherlv_23=(Token)match(input,20,FOLLOW_19); 

                    	    					newLeafNode(otherlv_23, grammarAccess.getEventAccess().getCommaKeyword_12_2_0());
                    	    				
                    	    // InternalCalendarDSL.g:475:5: ( (lv_reminders_24_0= ruleReminder ) )
                    	    // InternalCalendarDSL.g:476:6: (lv_reminders_24_0= ruleReminder )
                    	    {
                    	    // InternalCalendarDSL.g:476:6: (lv_reminders_24_0= ruleReminder )
                    	    // InternalCalendarDSL.g:477:7: lv_reminders_24_0= ruleReminder
                    	    {

                    	    							newCompositeNode(grammarAccess.getEventAccess().getRemindersReminderParserRuleCall_12_2_1_0());
                    	    						
                    	    pushFollow(FOLLOW_20);
                    	    lv_reminders_24_0=ruleReminder();

                    	    state._fsp--;


                    	    							if (current==null) {
                    	    								current = createModelElementForParent(grammarAccess.getEventRule());
                    	    							}
                    	    							add(
                    	    								current,
                    	    								"reminders",
                    	    								lv_reminders_24_0,
                    	    								"org.example.calendar.CalendarDSL.Reminder");
                    	    							afterParserOrEnumRuleCall();
                    	    						

                    	    }


                    	    }


                    	    }
                    	    break;

                    	default :
                    	    break loop11;
                        }
                    } while (true);


                    }
                    break;

            }

            otherlv_25=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_25, grammarAccess.getEventAccess().getRightCurlyBracketKeyword_13());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEvent"


    // $ANTLR start "entryRuleCategory"
    // InternalCalendarDSL.g:504:1: entryRuleCategory returns [EObject current=null] : iv_ruleCategory= ruleCategory EOF ;
    public final EObject entryRuleCategory() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCategory = null;


        try {
            // InternalCalendarDSL.g:504:49: (iv_ruleCategory= ruleCategory EOF )
            // InternalCalendarDSL.g:505:2: iv_ruleCategory= ruleCategory EOF
            {
             newCompositeNode(grammarAccess.getCategoryRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCategory=ruleCategory();

            state._fsp--;

             current =iv_ruleCategory; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCategory"


    // $ANTLR start "ruleCategory"
    // InternalCalendarDSL.g:511:1: ruleCategory returns [EObject current=null] : (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) ) ;
    public final EObject ruleCategory() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;


        	enterRule();

        try {
            // InternalCalendarDSL.g:517:2: ( (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) ) )
            // InternalCalendarDSL.g:518:2: (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) )
            {
            // InternalCalendarDSL.g:518:2: (otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) ) )
            // InternalCalendarDSL.g:519:3: otherlv_0= 'category' ( (lv_name_1_0= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,24,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCategoryAccess().getCategoryKeyword_0());
            		
            // InternalCalendarDSL.g:523:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalCalendarDSL.g:524:4: (lv_name_1_0= RULE_ID )
            {
            // InternalCalendarDSL.g:524:4: (lv_name_1_0= RULE_ID )
            // InternalCalendarDSL.g:525:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCategoryAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCategoryRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCategory"


    // $ANTLR start "entryRuleParticipant"
    // InternalCalendarDSL.g:545:1: entryRuleParticipant returns [EObject current=null] : iv_ruleParticipant= ruleParticipant EOF ;
    public final EObject entryRuleParticipant() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleParticipant = null;


        try {
            // InternalCalendarDSL.g:545:52: (iv_ruleParticipant= ruleParticipant EOF )
            // InternalCalendarDSL.g:546:2: iv_ruleParticipant= ruleParticipant EOF
            {
             newCompositeNode(grammarAccess.getParticipantRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleParticipant=ruleParticipant();

            state._fsp--;

             current =iv_ruleParticipant; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleParticipant"


    // $ANTLR start "ruleParticipant"
    // InternalCalendarDSL.g:552:1: ruleParticipant returns [EObject current=null] : (otherlv_0= 'participant' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'email' ( (lv_email_4_0= RULE_STRING ) ) )? otherlv_5= '}' ) ;
    public final EObject ruleParticipant() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_email_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalCalendarDSL.g:558:2: ( (otherlv_0= 'participant' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'email' ( (lv_email_4_0= RULE_STRING ) ) )? otherlv_5= '}' ) )
            // InternalCalendarDSL.g:559:2: (otherlv_0= 'participant' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'email' ( (lv_email_4_0= RULE_STRING ) ) )? otherlv_5= '}' )
            {
            // InternalCalendarDSL.g:559:2: (otherlv_0= 'participant' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'email' ( (lv_email_4_0= RULE_STRING ) ) )? otherlv_5= '}' )
            // InternalCalendarDSL.g:560:3: otherlv_0= 'participant' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'email' ( (lv_email_4_0= RULE_STRING ) ) )? otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,25,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getParticipantAccess().getParticipantKeyword_0());
            		
            // InternalCalendarDSL.g:564:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalCalendarDSL.g:565:4: (lv_name_1_0= RULE_ID )
            {
            // InternalCalendarDSL.g:565:4: (lv_name_1_0= RULE_ID )
            // InternalCalendarDSL.g:566:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getParticipantAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getParticipantRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getParticipantAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalCalendarDSL.g:586:3: (otherlv_3= 'email' ( (lv_email_4_0= RULE_STRING ) ) )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==26) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalCalendarDSL.g:587:4: otherlv_3= 'email' ( (lv_email_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,26,FOLLOW_7); 

                    				newLeafNode(otherlv_3, grammarAccess.getParticipantAccess().getEmailKeyword_3_0());
                    			
                    // InternalCalendarDSL.g:591:4: ( (lv_email_4_0= RULE_STRING ) )
                    // InternalCalendarDSL.g:592:5: (lv_email_4_0= RULE_STRING )
                    {
                    // InternalCalendarDSL.g:592:5: (lv_email_4_0= RULE_STRING )
                    // InternalCalendarDSL.g:593:6: lv_email_4_0= RULE_STRING
                    {
                    lv_email_4_0=(Token)match(input,RULE_STRING,FOLLOW_22); 

                    						newLeafNode(lv_email_4_0, grammarAccess.getParticipantAccess().getEmailSTRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getParticipantRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"email",
                    							lv_email_4_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_5=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getParticipantAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleParticipant"


    // $ANTLR start "entryRuleLocation"
    // InternalCalendarDSL.g:618:1: entryRuleLocation returns [EObject current=null] : iv_ruleLocation= ruleLocation EOF ;
    public final EObject entryRuleLocation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLocation = null;


        try {
            // InternalCalendarDSL.g:618:49: (iv_ruleLocation= ruleLocation EOF )
            // InternalCalendarDSL.g:619:2: iv_ruleLocation= ruleLocation EOF
            {
             newCompositeNode(grammarAccess.getLocationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLocation=ruleLocation();

            state._fsp--;

             current =iv_ruleLocation; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLocation"


    // $ANTLR start "ruleLocation"
    // InternalCalendarDSL.g:625:1: ruleLocation returns [EObject current=null] : (otherlv_0= 'location' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'address' ( (lv_address_4_0= RULE_STRING ) ) )? otherlv_5= '}' ) ;
    public final EObject ruleLocation() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_address_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalCalendarDSL.g:631:2: ( (otherlv_0= 'location' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'address' ( (lv_address_4_0= RULE_STRING ) ) )? otherlv_5= '}' ) )
            // InternalCalendarDSL.g:632:2: (otherlv_0= 'location' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'address' ( (lv_address_4_0= RULE_STRING ) ) )? otherlv_5= '}' )
            {
            // InternalCalendarDSL.g:632:2: (otherlv_0= 'location' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'address' ( (lv_address_4_0= RULE_STRING ) ) )? otherlv_5= '}' )
            // InternalCalendarDSL.g:633:3: otherlv_0= 'location' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' (otherlv_3= 'address' ( (lv_address_4_0= RULE_STRING ) ) )? otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,17,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getLocationAccess().getLocationKeyword_0());
            		
            // InternalCalendarDSL.g:637:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalCalendarDSL.g:638:4: (lv_name_1_0= RULE_ID )
            {
            // InternalCalendarDSL.g:638:4: (lv_name_1_0= RULE_ID )
            // InternalCalendarDSL.g:639:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getLocationAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLocationRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_23); 

            			newLeafNode(otherlv_2, grammarAccess.getLocationAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalCalendarDSL.g:659:3: (otherlv_3= 'address' ( (lv_address_4_0= RULE_STRING ) ) )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==27) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalCalendarDSL.g:660:4: otherlv_3= 'address' ( (lv_address_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,27,FOLLOW_7); 

                    				newLeafNode(otherlv_3, grammarAccess.getLocationAccess().getAddressKeyword_3_0());
                    			
                    // InternalCalendarDSL.g:664:4: ( (lv_address_4_0= RULE_STRING ) )
                    // InternalCalendarDSL.g:665:5: (lv_address_4_0= RULE_STRING )
                    {
                    // InternalCalendarDSL.g:665:5: (lv_address_4_0= RULE_STRING )
                    // InternalCalendarDSL.g:666:6: lv_address_4_0= RULE_STRING
                    {
                    lv_address_4_0=(Token)match(input,RULE_STRING,FOLLOW_22); 

                    						newLeafNode(lv_address_4_0, grammarAccess.getLocationAccess().getAddressSTRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getLocationRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"address",
                    							lv_address_4_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_5=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getLocationAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLocation"


    // $ANTLR start "entryRuleRecurrenceRule"
    // InternalCalendarDSL.g:691:1: entryRuleRecurrenceRule returns [EObject current=null] : iv_ruleRecurrenceRule= ruleRecurrenceRule EOF ;
    public final EObject entryRuleRecurrenceRule() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRecurrenceRule = null;


        try {
            // InternalCalendarDSL.g:691:55: (iv_ruleRecurrenceRule= ruleRecurrenceRule EOF )
            // InternalCalendarDSL.g:692:2: iv_ruleRecurrenceRule= ruleRecurrenceRule EOF
            {
             newCompositeNode(grammarAccess.getRecurrenceRuleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRecurrenceRule=ruleRecurrenceRule();

            state._fsp--;

             current =iv_ruleRecurrenceRule; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRecurrenceRule"


    // $ANTLR start "ruleRecurrenceRule"
    // InternalCalendarDSL.g:698:1: ruleRecurrenceRule returns [EObject current=null] : (otherlv_0= 'every' ( (lv_frequency_1_0= ruleRecurrenceFrequency ) ) (otherlv_2= 'until' ( (lv_until_3_0= ruleDateTime ) ) )? ) ;
    public final EObject ruleRecurrenceRule() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Enumerator lv_frequency_1_0 = null;

        AntlrDatatypeRuleToken lv_until_3_0 = null;



        	enterRule();

        try {
            // InternalCalendarDSL.g:704:2: ( (otherlv_0= 'every' ( (lv_frequency_1_0= ruleRecurrenceFrequency ) ) (otherlv_2= 'until' ( (lv_until_3_0= ruleDateTime ) ) )? ) )
            // InternalCalendarDSL.g:705:2: (otherlv_0= 'every' ( (lv_frequency_1_0= ruleRecurrenceFrequency ) ) (otherlv_2= 'until' ( (lv_until_3_0= ruleDateTime ) ) )? )
            {
            // InternalCalendarDSL.g:705:2: (otherlv_0= 'every' ( (lv_frequency_1_0= ruleRecurrenceFrequency ) ) (otherlv_2= 'until' ( (lv_until_3_0= ruleDateTime ) ) )? )
            // InternalCalendarDSL.g:706:3: otherlv_0= 'every' ( (lv_frequency_1_0= ruleRecurrenceFrequency ) ) (otherlv_2= 'until' ( (lv_until_3_0= ruleDateTime ) ) )?
            {
            otherlv_0=(Token)match(input,28,FOLLOW_24); 

            			newLeafNode(otherlv_0, grammarAccess.getRecurrenceRuleAccess().getEveryKeyword_0());
            		
            // InternalCalendarDSL.g:710:3: ( (lv_frequency_1_0= ruleRecurrenceFrequency ) )
            // InternalCalendarDSL.g:711:4: (lv_frequency_1_0= ruleRecurrenceFrequency )
            {
            // InternalCalendarDSL.g:711:4: (lv_frequency_1_0= ruleRecurrenceFrequency )
            // InternalCalendarDSL.g:712:5: lv_frequency_1_0= ruleRecurrenceFrequency
            {

            					newCompositeNode(grammarAccess.getRecurrenceRuleAccess().getFrequencyRecurrenceFrequencyEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_25);
            lv_frequency_1_0=ruleRecurrenceFrequency();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getRecurrenceRuleRule());
            					}
            					set(
            						current,
            						"frequency",
            						lv_frequency_1_0,
            						"org.example.calendar.CalendarDSL.RecurrenceFrequency");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalCalendarDSL.g:729:3: (otherlv_2= 'until' ( (lv_until_3_0= ruleDateTime ) ) )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==29) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalCalendarDSL.g:730:4: otherlv_2= 'until' ( (lv_until_3_0= ruleDateTime ) )
                    {
                    otherlv_2=(Token)match(input,29,FOLLOW_9); 

                    				newLeafNode(otherlv_2, grammarAccess.getRecurrenceRuleAccess().getUntilKeyword_2_0());
                    			
                    // InternalCalendarDSL.g:734:4: ( (lv_until_3_0= ruleDateTime ) )
                    // InternalCalendarDSL.g:735:5: (lv_until_3_0= ruleDateTime )
                    {
                    // InternalCalendarDSL.g:735:5: (lv_until_3_0= ruleDateTime )
                    // InternalCalendarDSL.g:736:6: lv_until_3_0= ruleDateTime
                    {

                    						newCompositeNode(grammarAccess.getRecurrenceRuleAccess().getUntilDateTimeParserRuleCall_2_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_until_3_0=ruleDateTime();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getRecurrenceRuleRule());
                    						}
                    						set(
                    							current,
                    							"until",
                    							lv_until_3_0,
                    							"org.example.calendar.CalendarDSL.DateTime");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRecurrenceRule"


    // $ANTLR start "entryRuleReminder"
    // InternalCalendarDSL.g:758:1: entryRuleReminder returns [EObject current=null] : iv_ruleReminder= ruleReminder EOF ;
    public final EObject entryRuleReminder() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleReminder = null;


        try {
            // InternalCalendarDSL.g:758:49: (iv_ruleReminder= ruleReminder EOF )
            // InternalCalendarDSL.g:759:2: iv_ruleReminder= ruleReminder EOF
            {
             newCompositeNode(grammarAccess.getReminderRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleReminder=ruleReminder();

            state._fsp--;

             current =iv_ruleReminder; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleReminder"


    // $ANTLR start "ruleReminder"
    // InternalCalendarDSL.g:765:1: ruleReminder returns [EObject current=null] : (otherlv_0= 'reminder' ( (lv_minutesBefore_1_0= RULE_INT ) ) otherlv_2= 'min' ) ;
    public final EObject ruleReminder() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_minutesBefore_1_0=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalCalendarDSL.g:771:2: ( (otherlv_0= 'reminder' ( (lv_minutesBefore_1_0= RULE_INT ) ) otherlv_2= 'min' ) )
            // InternalCalendarDSL.g:772:2: (otherlv_0= 'reminder' ( (lv_minutesBefore_1_0= RULE_INT ) ) otherlv_2= 'min' )
            {
            // InternalCalendarDSL.g:772:2: (otherlv_0= 'reminder' ( (lv_minutesBefore_1_0= RULE_INT ) ) otherlv_2= 'min' )
            // InternalCalendarDSL.g:773:3: otherlv_0= 'reminder' ( (lv_minutesBefore_1_0= RULE_INT ) ) otherlv_2= 'min'
            {
            otherlv_0=(Token)match(input,30,FOLLOW_9); 

            			newLeafNode(otherlv_0, grammarAccess.getReminderAccess().getReminderKeyword_0());
            		
            // InternalCalendarDSL.g:777:3: ( (lv_minutesBefore_1_0= RULE_INT ) )
            // InternalCalendarDSL.g:778:4: (lv_minutesBefore_1_0= RULE_INT )
            {
            // InternalCalendarDSL.g:778:4: (lv_minutesBefore_1_0= RULE_INT )
            // InternalCalendarDSL.g:779:5: lv_minutesBefore_1_0= RULE_INT
            {
            lv_minutesBefore_1_0=(Token)match(input,RULE_INT,FOLLOW_26); 

            					newLeafNode(lv_minutesBefore_1_0, grammarAccess.getReminderAccess().getMinutesBeforeINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getReminderRule());
            					}
            					setWithLastConsumed(
            						current,
            						"minutesBefore",
            						lv_minutesBefore_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_2=(Token)match(input,31,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getReminderAccess().getMinKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleReminder"


    // $ANTLR start "entryRuleDateTime"
    // InternalCalendarDSL.g:803:1: entryRuleDateTime returns [String current=null] : iv_ruleDateTime= ruleDateTime EOF ;
    public final String entryRuleDateTime() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleDateTime = null;


        try {
            // InternalCalendarDSL.g:803:48: (iv_ruleDateTime= ruleDateTime EOF )
            // InternalCalendarDSL.g:804:2: iv_ruleDateTime= ruleDateTime EOF
            {
             newCompositeNode(grammarAccess.getDateTimeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDateTime=ruleDateTime();

            state._fsp--;

             current =iv_ruleDateTime.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDateTime"


    // $ANTLR start "ruleDateTime"
    // InternalCalendarDSL.g:810:1: ruleDateTime returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_INT_0= RULE_INT kw= '-' this_INT_2= RULE_INT kw= '-' this_INT_4= RULE_INT kw= 'T' this_INT_6= RULE_INT kw= ':' this_INT_8= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleDateTime() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_INT_0=null;
        Token kw=null;
        Token this_INT_2=null;
        Token this_INT_4=null;
        Token this_INT_6=null;
        Token this_INT_8=null;


        	enterRule();

        try {
            // InternalCalendarDSL.g:816:2: ( (this_INT_0= RULE_INT kw= '-' this_INT_2= RULE_INT kw= '-' this_INT_4= RULE_INT kw= 'T' this_INT_6= RULE_INT kw= ':' this_INT_8= RULE_INT ) )
            // InternalCalendarDSL.g:817:2: (this_INT_0= RULE_INT kw= '-' this_INT_2= RULE_INT kw= '-' this_INT_4= RULE_INT kw= 'T' this_INT_6= RULE_INT kw= ':' this_INT_8= RULE_INT )
            {
            // InternalCalendarDSL.g:817:2: (this_INT_0= RULE_INT kw= '-' this_INT_2= RULE_INT kw= '-' this_INT_4= RULE_INT kw= 'T' this_INT_6= RULE_INT kw= ':' this_INT_8= RULE_INT )
            // InternalCalendarDSL.g:818:3: this_INT_0= RULE_INT kw= '-' this_INT_2= RULE_INT kw= '-' this_INT_4= RULE_INT kw= 'T' this_INT_6= RULE_INT kw= ':' this_INT_8= RULE_INT
            {
            this_INT_0=(Token)match(input,RULE_INT,FOLLOW_27); 

            			current.merge(this_INT_0);
            		

            			newLeafNode(this_INT_0, grammarAccess.getDateTimeAccess().getINTTerminalRuleCall_0());
            		
            kw=(Token)match(input,32,FOLLOW_9); 

            			current.merge(kw);
            			newLeafNode(kw, grammarAccess.getDateTimeAccess().getHyphenMinusKeyword_1());
            		
            this_INT_2=(Token)match(input,RULE_INT,FOLLOW_27); 

            			current.merge(this_INT_2);
            		

            			newLeafNode(this_INT_2, grammarAccess.getDateTimeAccess().getINTTerminalRuleCall_2());
            		
            kw=(Token)match(input,32,FOLLOW_9); 

            			current.merge(kw);
            			newLeafNode(kw, grammarAccess.getDateTimeAccess().getHyphenMinusKeyword_3());
            		
            this_INT_4=(Token)match(input,RULE_INT,FOLLOW_28); 

            			current.merge(this_INT_4);
            		

            			newLeafNode(this_INT_4, grammarAccess.getDateTimeAccess().getINTTerminalRuleCall_4());
            		
            kw=(Token)match(input,33,FOLLOW_9); 

            			current.merge(kw);
            			newLeafNode(kw, grammarAccess.getDateTimeAccess().getTKeyword_5());
            		
            this_INT_6=(Token)match(input,RULE_INT,FOLLOW_29); 

            			current.merge(this_INT_6);
            		

            			newLeafNode(this_INT_6, grammarAccess.getDateTimeAccess().getINTTerminalRuleCall_6());
            		
            kw=(Token)match(input,34,FOLLOW_9); 

            			current.merge(kw);
            			newLeafNode(kw, grammarAccess.getDateTimeAccess().getColonKeyword_7());
            		
            this_INT_8=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_8);
            		

            			newLeafNode(this_INT_8, grammarAccess.getDateTimeAccess().getINTTerminalRuleCall_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDateTime"


    // $ANTLR start "ruleRecurrenceFrequency"
    // InternalCalendarDSL.g:877:1: ruleRecurrenceFrequency returns [Enumerator current=null] : ( (enumLiteral_0= 'daily' ) | (enumLiteral_1= 'weekly' ) | (enumLiteral_2= 'monthly' ) ) ;
    public final Enumerator ruleRecurrenceFrequency() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalCalendarDSL.g:883:2: ( ( (enumLiteral_0= 'daily' ) | (enumLiteral_1= 'weekly' ) | (enumLiteral_2= 'monthly' ) ) )
            // InternalCalendarDSL.g:884:2: ( (enumLiteral_0= 'daily' ) | (enumLiteral_1= 'weekly' ) | (enumLiteral_2= 'monthly' ) )
            {
            // InternalCalendarDSL.g:884:2: ( (enumLiteral_0= 'daily' ) | (enumLiteral_1= 'weekly' ) | (enumLiteral_2= 'monthly' ) )
            int alt16=3;
            switch ( input.LA(1) ) {
            case 35:
                {
                alt16=1;
                }
                break;
            case 36:
                {
                alt16=2;
                }
                break;
            case 37:
                {
                alt16=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }

            switch (alt16) {
                case 1 :
                    // InternalCalendarDSL.g:885:3: (enumLiteral_0= 'daily' )
                    {
                    // InternalCalendarDSL.g:885:3: (enumLiteral_0= 'daily' )
                    // InternalCalendarDSL.g:886:4: enumLiteral_0= 'daily'
                    {
                    enumLiteral_0=(Token)match(input,35,FOLLOW_2); 

                    				current = grammarAccess.getRecurrenceFrequencyAccess().getDAILYEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getRecurrenceFrequencyAccess().getDAILYEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalCalendarDSL.g:893:3: (enumLiteral_1= 'weekly' )
                    {
                    // InternalCalendarDSL.g:893:3: (enumLiteral_1= 'weekly' )
                    // InternalCalendarDSL.g:894:4: enumLiteral_1= 'weekly'
                    {
                    enumLiteral_1=(Token)match(input,36,FOLLOW_2); 

                    				current = grammarAccess.getRecurrenceFrequencyAccess().getWEEKLYEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getRecurrenceFrequencyAccess().getWEEKLYEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalCalendarDSL.g:901:3: (enumLiteral_2= 'monthly' )
                    {
                    // InternalCalendarDSL.g:901:3: (enumLiteral_2= 'monthly' )
                    // InternalCalendarDSL.g:902:4: enumLiteral_2= 'monthly'
                    {
                    enumLiteral_2=(Token)match(input,37,FOLLOW_2); 

                    				current = grammarAccess.getRecurrenceFrequencyAccess().getMONTHLYEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getRecurrenceFrequencyAccess().getMONTHLYEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRecurrenceFrequency"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000003000802L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000006000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000EE2000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000EC2000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000E82000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000F02000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000D02000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000802000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000102000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000004002000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000008002000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000003800000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000020000002L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000400000000L});

}