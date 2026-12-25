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

package com.google.cloud.enterpriseknowledgegraph.v1;

// [START enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjobs_list]
import com.google.cloud.enterpriseknowledgegraph.v1.EnterpriseKnowledgeGraphServiceClient;
import com.google.cloud.enterpriseknowledgegraph.v1.EntityReconciliationJob;
import java.io.IOException;

public class ListEntityReconciliationJobs {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listEntityReconciliationJobs(projectId, locationId);
  }

  public static void listEntityReconciliationJobs(String projectId, String locationId)
      throws IOException {
    try (EnterpriseKnowledgeGraphServiceClient client =
        EnterpriseKnowledgeGraphServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      int count = 0;
      for (EntityReconciliationJob job : client.listEntityReconciliationJobs(parent).iterateAll()) {
        count++;
        System.out.println("Job name: " + job.getName());
        System.out.println("Job state: " + job.getState());
      }
      System.out.println("Total entity reconciliation jobs: " + count);
    }
  }
}
// [END enterpriseknowledgegraph_v1_enterpriseknowledgegraphservice_entityreconciliationjobs_list]