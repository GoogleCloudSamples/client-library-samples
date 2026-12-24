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

// [START eventarc_v1_eventarc_enrollment_get]
import com.google.cloud.eventarc.v1.Enrollment;
import com.google.cloud.eventarc.v1.EnrollmentName;
import com.google.cloud.eventarc.v1.EventarcClient;
import java.io.IOException;

public class GetEnrollment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String enrollmentId = "example-enrollment_id";
    getEnrollment(projectId, locationId, enrollmentId);
  }

  public static void getEnrollment(String projectId, String locationId, String enrollmentId)
      throws Exception {
    try (EventarcClient client = EventarcClient.create()) {
      String name = EnrollmentName.of(projectId, locationId, enrollmentId).toString();
      Enrollment enrollment = client.getEnrollment(name);
      System.out.println("Retrieved enrollment: " + enrollment.getName());
    }
  }
}
// [END eventarc_v1_eventarc_enrollment_get]