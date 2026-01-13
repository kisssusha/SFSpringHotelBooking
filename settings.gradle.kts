rootProject.name = "SFSpringHotelBooking"
include(
    ":api-gateway",
    ":booking-service",
    ":eureka-server",
    ":hotel-service"
)

include("build-logic")