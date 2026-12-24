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

package com.google.cloud.eventarc.v1;

// [START eventarc_v1_eventarc_enrollment_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.eventarc.v1.Enrollment;
import com.google.cloud.eventarc.v1.EnrollmentName;
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateEnrollment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String enrollmentId = "example-enrollment_id";
    updateEnrollment(projectId, locationId, enrollmentId);
  }

  public static void updateEnrollment(String projectId, String locationId, String enrollmentId)
      throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      Enrollment enrollment =
          Enrollment.newBuilder()
              .setName(EnrollmentName.of(projectId, locationId, enrollmentId).toString())
              .setDisplayName("Updated Enrollment")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Enrollment response =
          client.updateEnrollmentAsync(enrollment, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated enrollment: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the enrollment exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateEnrollment request failed for enrollment "
              + enrollmentId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the enrollment exists and the ID is correct: "
                + e.getCause().getMessage());
      } else if (e.getCause() instanceof ApiException) {
        System.err.println(
            "Error: UpdateEnrollment request failed for enrollment "
                + enrollmentId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getCause().getMessage());
      } else {
        System.err.println(
            "Error: UpdateEnrollment operation failed for enrollment "
                + enrollmentId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          "Error: UpdateEnrollment operation timed out or was interrupted for enrollment "
              + enrollmentId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END eventarc_v1_eventarc_enrollment_update]