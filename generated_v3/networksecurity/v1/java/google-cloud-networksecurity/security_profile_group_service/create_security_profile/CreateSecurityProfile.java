// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_securityprofilegroupservice_securityprofile_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networksecurity.v1.SecurityProfile;
import com.google.cloud.networksecurity.v1.SecurityProfileGroupServiceClient;
import com.google.cloud.networksecurity.v1.Severity;
import com.google.cloud.networksecurity.v1.SeverityOverride;
import com.google.cloud.networksecurity.v1.ThreatAction;
import com.google.cloud.networksecurity.v1.ThreatPreventionProfile;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateSecurityProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String securityProfileId = "example-security-profile-id";
    createSecurityProfile(projectId, locationId, securityProfileId);
  }

  public static void createSecurityProfile(
      String projectId, String locationId, String securityProfileId) throws Exception {
    try (SecurityProfileGroupServiceClient client = SecurityProfileGroupServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      SeverityOverride severityOverride =
          SeverityOverride.newBuilder()
              .setAction(ThreatAction.DENY)
              .setSeverity(Severity.CRITICAL)
              .build();

      ThreatPreventionProfile threatPreventionProfile =
          ThreatPreventionProfile.newBuilder()
              .addSeverityOverrides(severityOverride)
              .build();

      SecurityProfile securityProfile =
          SecurityProfile.newBuilder()
              .setType(SecurityProfile.ProfileType.THREAT_PREVENTION)
              .setDescription("Example threat prevention security profile")
              .setThreatPreventionProfile(threatPreventionProfile)
              .build();

      SecurityProfile response =
          client
              .createSecurityProfileAsync(parent, securityProfile, securityProfileId)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Created Security Profile: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the resource ID is unique and not already in use: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateSecurityProfile request failed for security profile %s in location %s"
                  + " in project %s: %s",
              securityProfileId, locationId, projectId, e.getMessage()));
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof AlreadyExistsException) {
        System.err.println(
            "Error: Check that the resource ID is unique and not already in use: "
                + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            String.format(
                "Error: CreateSecurityProfile operation failed for security profile %s in location"
                    + " %s in project %s: %s",
                securityProfileId, locationId, projectId, cause.getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: CreateSecurityProfile operation failed for security profile %s in location"
                    + " %s in project %s: %s",
                securityProfileId, locationId, projectId, e.getMessage()));
      }
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: CreateSecurityProfile operation was interrupted for security profile %s in"
                  + " location %s in project %s: %s",
              securityProfileId, locationId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          String.format(
              "Error: CreateSecurityProfile operation timed out for security profile %s in"
                  + " location %s in project %s: %s",
              securityProfileId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize SecurityProfileGroupServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END networksecurity_v1_securityprofilegroupservice_securityprofile_create]