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

package com.google.cloud.discoveryengine.v1beta;

// [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.type.Date;
import java.io.IOException;
import java.time.LocalDate;

public class CreateLicenseConfig {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "global";
    String licenseConfigId = "notebooklm";
    createLicenseConfig(projectId, locationId, licenseConfigId);
  }

  public static void createLicenseConfig(
      String projectId, String locationId, String licenseConfigId) {
    try (LicenseConfigServiceClient client = LicenseConfigServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      // The start date must be a future date relative to the current date.
      LocalDate futureDate = LocalDate.now().plusDays(1);
      LicenseConfig licenseConfig =
          LicenseConfig.newBuilder()
              .setLicenseCount(15)
              .setSubscriptionTier(SubscriptionTier.SUBSCRIPTION_TIER_NOTEBOOK_LM)
              .setStartDate(
                  Date.newBuilder()
                      .setYear(futureDate.getYear())
                      .setMonth(futureDate.getMonthValue())
                      .setDay(futureDate.getDayOfMonth())
                      .build())
              .setSubscriptionTerm(SubscriptionTerm.SUBSCRIPTION_TERM_ONE_YEAR)
              .build();

      CreateLicenseConfigRequest request =
          CreateLicenseConfigRequest.newBuilder()
              .setParent(parent)
              .setLicenseConfig(licenseConfig)
              .setLicenseConfigId(licenseConfigId)
              .build();

      LicenseConfig response = client.createLicenseConfig(request);
      System.out.println("Created license config: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the license configuration ID is unique or update the existing"
              + " configuration: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateLicenseConfig request failed for license config "
              + licenseConfigId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create LicenseConfigServiceClient for project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]