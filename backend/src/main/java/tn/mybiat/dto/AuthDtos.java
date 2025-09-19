package tn.mybiat.dto;

public class AuthDtos {
    public record LoginRequest(String email, String password) {}
    public record TokenPair(String accessToken, String refreshToken) {}
    public record RefreshRequest(String refreshToken) {}
    public record CinCheck(String cin){}




}
