import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Listings from  '@/pages/Listings.vue';
import ListingDetail from  '@/pages/ListingDetail.vue';
import Bookings from  '@/pages/Bookings.vue';
import BookingDetail from  '@/pages/BookingDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Payments from  '@/pages/Payments.vue';
import PaymentDetail from  '@/pages/PaymentDetail.vue';
import Messages from  '@/pages/Messages.vue';
import MessageDetail from  '@/pages/MessageDetail.vue';
import Amenitys from  '@/pages/Amenitys.vue';
import AmenityDetail from  '@/pages/AmenityDetail.vue';
import Discounts from  '@/pages/Discounts.vue';
import DiscountDetail from  '@/pages/DiscountDetail.vue';
import Notifications from  '@/pages/Notifications.vue';
import NotificationDetail from  '@/pages/NotificationDetail.vue';
import HostProfiles from  '@/pages/HostProfiles.vue';
import HostProfileDetail from  '@/pages/HostProfileDetail.vue';
import Promotions from  '@/pages/Promotions.vue';
import PromotionDetail from  '@/pages/PromotionDetail.vue';
import SupportTickets from  '@/pages/SupportTickets.vue';
import SupportTicketDetail from  '@/pages/SupportTicketDetail.vue';
import Issues from  '@/pages/Issues.vue';
import IssueDetail from  '@/pages/IssueDetail.vue';
import Favorites from  '@/pages/Favorites.vue';
import FavoriteDetail from  '@/pages/FavoriteDetail.vue';
import Calendars from  '@/pages/Calendars.vue';
import CalendarDetail from  '@/pages/CalendarDetail.vue';
import Experiences from  '@/pages/Experiences.vue';
import ExperienceDetail from  '@/pages/ExperienceDetail.vue';
import ExperienceBookings from  '@/pages/ExperienceBookings.vue';
import ExperienceBookingDetail from  '@/pages/ExperienceBookingDetail.vue';
import Policys from  '@/pages/Policys.vue';
import PolicyDetail from  '@/pages/PolicyDetail.vue';
import CityGuides from  '@/pages/CityGuides.vue';
import CityGuideDetail from  '@/pages/CityGuideDetail.vue';
import Images from  '@/pages/Images.vue';
import ImageDetail from  '@/pages/ImageDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/users',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/listings',
		name: 'Listings',
		layout: DefaultLayout,
		component: Listings,
	},
	{
	    path: '/listing/:listingId', 
	    name: 'ListingDetail',
		layout: DefaultLayout,
	    component: ListingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/bookings',
		name: 'Bookings',
		layout: DefaultLayout,
		component: Bookings,
	},
	{
	    path: '/booking/:bookingId', 
	    name: 'BookingDetail',
		layout: DefaultLayout,
	    component: BookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payments',
		name: 'Payments',
		layout: DefaultLayout,
		component: Payments,
	},
	{
	    path: '/payment/:paymentId', 
	    name: 'PaymentDetail',
		layout: DefaultLayout,
	    component: PaymentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/messages',
		name: 'Messages',
		layout: DefaultLayout,
		component: Messages,
	},
	{
	    path: '/message/:messageId', 
	    name: 'MessageDetail',
		layout: DefaultLayout,
	    component: MessageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/amenitys',
		name: 'Amenitys',
		layout: DefaultLayout,
		component: Amenitys,
	},
	{
	    path: '/amenity/:amenityId', 
	    name: 'AmenityDetail',
		layout: DefaultLayout,
	    component: AmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/discounts',
		name: 'Discounts',
		layout: DefaultLayout,
		component: Discounts,
	},
	{
	    path: '/discount/:discountId', 
	    name: 'DiscountDetail',
		layout: DefaultLayout,
	    component: DiscountDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notifications',
		name: 'Notifications',
		layout: DefaultLayout,
		component: Notifications,
	},
	{
	    path: '/notification/:notificationId', 
	    name: 'NotificationDetail',
		layout: DefaultLayout,
	    component: NotificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hostProfiles',
		name: 'HostProfiles',
		layout: DefaultLayout,
		component: HostProfiles,
	},
	{
	    path: '/hostProfile/:hostProfileId', 
	    name: 'HostProfileDetail',
		layout: DefaultLayout,
	    component: HostProfileDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/promotions',
		name: 'Promotions',
		layout: DefaultLayout,
		component: Promotions,
	},
	{
	    path: '/promotion/:promotionId', 
	    name: 'PromotionDetail',
		layout: DefaultLayout,
	    component: PromotionDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/supportTickets',
		name: 'SupportTickets',
		layout: DefaultLayout,
		component: SupportTickets,
	},
	{
	    path: '/supportTicket/:supportTicketId', 
	    name: 'SupportTicketDetail',
		layout: DefaultLayout,
	    component: SupportTicketDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/issues',
		name: 'Issues',
		layout: DefaultLayout,
		component: Issues,
	},
	{
	    path: '/issue/:issueId', 
	    name: 'IssueDetail',
		layout: DefaultLayout,
	    component: IssueDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/favorites',
		name: 'Favorites',
		layout: DefaultLayout,
		component: Favorites,
	},
	{
	    path: '/favorite/:favoriteId', 
	    name: 'FavoriteDetail',
		layout: DefaultLayout,
	    component: FavoriteDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/calendars',
		name: 'Calendars',
		layout: DefaultLayout,
		component: Calendars,
	},
	{
	    path: '/calendar/:calendarId', 
	    name: 'CalendarDetail',
		layout: DefaultLayout,
	    component: CalendarDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/experiences',
		name: 'Experiences',
		layout: DefaultLayout,
		component: Experiences,
	},
	{
	    path: '/experience/:experienceId', 
	    name: 'ExperienceDetail',
		layout: DefaultLayout,
	    component: ExperienceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/experienceBookings',
		name: 'ExperienceBookings',
		layout: DefaultLayout,
		component: ExperienceBookings,
	},
	{
	    path: '/experienceBooking/:experienceBookingId', 
	    name: 'ExperienceBookingDetail',
		layout: DefaultLayout,
	    component: ExperienceBookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/policys',
		name: 'Policys',
		layout: DefaultLayout,
		component: Policys,
	},
	{
	    path: '/policy/:policyId', 
	    name: 'PolicyDetail',
		layout: DefaultLayout,
	    component: PolicyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/cityGuides',
		name: 'CityGuides',
		layout: DefaultLayout,
		component: CityGuides,
	},
	{
	    path: '/cityGuide/:cityGuideId', 
	    name: 'CityGuideDetail',
		layout: DefaultLayout,
	    component: CityGuideDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/images',
		name: 'Images',
		layout: DefaultLayout,
		component: Images,
	},
	{
	    path: '/image/:imageId', 
	    name: 'ImageDetail',
		layout: DefaultLayout,
	    component: ImageDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
