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

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_annotate_assessment]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.AnnotateAssessmentRequest;
import com.google.recaptchaenterprise.v1.AnnotateAssessmentResponse;
import com.google.recaptchaenterprise.v1.AssessmentName;

public class AnnotateAssessment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String assessmentId = "example-assessment-id";
    annotateAssessment(projectId, assessmentId);
  }

  public static void annotateAssessment(String projectId, String assessmentId) throws Exception {
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      String name = AssessmentName.of(projectId, assessmentId).toString();
      AnnotateAssessmentRequest.Annotation annotation =
          AnnotateAssessmentRequest.Annotation.FRAUDULENT;

      AnnotateAssessmentResponse response = client.annotateAssessment(name, annotation);
      System.out.println("Annotated assessment: " + name);
    } catch (ApiException e) {
      System.err.println(
          "Error: AnnotateAssessment request failed for assessment "
              + assessmentId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_annotate_assessment]