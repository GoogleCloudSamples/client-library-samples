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

package com.google.cloud.cloudasset.v1;

// [START cloudasset_v1_assetservice_analyze_iam_policy_longrunning]
import com.google.cloud.asset.v1.AnalyzeIamPolicyLongrunningRequest;
import com.google.cloud.asset.v1.AnalyzeIamPolicyLongrunningResponse;
import com.google.cloud.asset.v1.AssetServiceClient;
import com.google.cloud.asset.v1.IamPolicyAnalysisOutputConfig;
import com.google.cloud.asset.v1.IamPolicyAnalysisQuery;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class AnalyzeIamPolicyLongrunning {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String bucketName = "example-bucket";
    analyzeIamPolicyLongrunning(projectId, bucketName);
  }

  /** Analyzes IAM policies for a project and writes the results to Cloud Storage. */
  public static void analyzeIamPolicyLongrunning(String projectId, String bucketName)
      throws IOException, ExecutionException, InterruptedException {
    try (AssetServiceClient client = AssetServiceClient.create()) {
      IamPolicyAnalysisOutputConfig outputConfig =
          IamPolicyAnalysisOutputConfig.newBuilder()
              .setGcsDestination(
                  IamPolicyAnalysisOutputConfig.GcsDestination.newBuilder()
                      .setUri("gs://" + bucketName + "/iam-analysis.json")
                      .build())
              .build();

      IamPolicyAnalysisQuery analysisQuery =
          IamPolicyAnalysisQuery.newBuilder()
              .setScope("projects/" + projectId)
              .setResourceSelector(
                  IamPolicyAnalysisQuery.ResourceSelector.newBuilder()
                      .setFullResourceName(
                          "//cloudresourcemanager.googleapis.com/projects/" + projectId)
                      .build())
              .build();

      AnalyzeIamPolicyLongrunningRequest request =
          AnalyzeIamPolicyLongrunningRequest.newBuilder()
              .setAnalysisQuery(analysisQuery)
              .setOutputConfig(outputConfig)
              .build();

      AnalyzeIamPolicyLongrunningResponse response =
          client.analyzeIamPolicyLongrunningAsync(request).get();

      System.out.println("Analysis completed successfully: " + response);
    }
  }
}
// [END cloudasset_v1_assetservice_analyze_iam_policy_longrunning]