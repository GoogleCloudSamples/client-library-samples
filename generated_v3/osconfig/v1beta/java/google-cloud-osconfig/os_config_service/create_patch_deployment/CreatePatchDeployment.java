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

package com.google.cloud.osconfig.v1beta;

// [START osconfig_v1beta_osconfigservice_patchdeployment_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.osconfig.v1beta.OsConfigServiceClient;
import com.google.cloud.osconfig.v1beta.PatchDeployments.CreatePatchDeploymentRequest;
import com.google.cloud.osconfig.v1beta.PatchDeployments.PatchDeployment;
import com.google.cloud.osconfig.v1beta.PatchDeployments.RecurringSchedule;
import com.google.cloud.osconfig.v1beta.PatchDeployments.WeeklySchedule;
import com.google.cloud.osconfig.v1beta.PatchJobs.PatchInstanceFilter;
import com.google.type.DayOfWeek;
import com.google.type.TimeOfDay;
import com.google.type.TimeZone;

public class CreatePatchDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String patchDeploymentId = "example-patch-deployment-id";
    createPatchDeployment(projectId, patchDeploymentId);
  }

  public static void createPatchDeployment(String projectId, String patchDeploymentId)
      throws Exception {
    try (OsConfigServiceClient client = OsConfigServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);

      TimeZone timeZone = TimeZone.newBuilder().setId("America/New_York").build();
      TimeOfDay timeOfDay =
          TimeOfDay.newBuilder().setHours(0).setMinutes(0).setSeconds(0).build();
      WeeklySchedule weeklySchedule =
          WeeklySchedule.newBuilder().setDayOfWeek(DayOfWeek.SUNDAY).build();

      RecurringSchedule recurringSchedule =
          RecurringSchedule.newBuilder()
              .setTimeZone(timeZone)
              .setTimeOfDay(timeOfDay)
              .setFrequency(RecurringSchedule.Frequency.WEEKLY)
              .setWeekly(weeklySchedule)
              .build();

      PatchInstanceFilter instanceFilter =
          PatchInstanceFilter.newBuilder().setAll(true).build();

      PatchDeployment patchDeployment =
          PatchDeployment.newBuilder()
              .setDescription("Weekly patch deployment for all instances")
              .setInstanceFilter(instanceFilter)
              .setRecurringSchedule(recurringSchedule)
              .build();

      CreatePatchDeploymentRequest request =
          CreatePatchDeploymentRequest.newBuilder()
              .setParent(parent)
              .setPatchDeploymentId(patchDeploymentId)
              .setPatchDeployment(patchDeployment)
              .build();

      PatchDeployment response = client.createPatchDeployment(request);
      System.out.println("Created patch deployment: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the patch deployment ID is unique within the project: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreatePatchDeployment request failed for patch deployment "
              + patchDeploymentId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END osconfig_v1beta_osconfigservice_patchdeployment_create]