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

package com.google.cloud.recaptchaenterprise.v1;

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_assessment_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.Assessment;
import com.google.recaptchaenterprise.v1.Event;
import java.io.IOException;

public class CreateAssessment {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String siteKey = "example-site-key";
    createAssessment(projectId, siteKey);
  }

  /** Create a reCAPTCHA Enterprise assessment for an event token and site key. */
  public static void createAssessment(String projectId, String siteKey) throws IOException {
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      // Format the parent resource path using the project identifier.
      String parent = String.format("projects/%s", projectId);

      // Set the event properties to validate against the reCAPTCHA key.
      Assessment assessment =
          Assessment.newBuilder()
              .setEvent(
                  Event.newBuilder()
                      .setToken("example-token")
                      .setSiteKey(siteKey)
                      .setExpectedAction("login")
                      .build())
              .build();

      try {
        Assessment response = client.createAssessment(parent, assessment);

        System.out.println("Assessment created: " + response.getName());
        System.out.println("Risk score: " + response.getRiskAnalysis().getScore());
        System.out.println("Token valid: " + response.getTokenProperties().getValid());
      } catch (ApiException e) {
        System.err.println(
            "error: createAssessment failed for project_id="
                + projectId
                + ", site_key="
                + siteKey
                + ": "
                + e.getMessage());
        throw e;
      }
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_assessment_create]