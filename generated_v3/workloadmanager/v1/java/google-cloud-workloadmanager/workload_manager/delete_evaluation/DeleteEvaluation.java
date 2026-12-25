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

package com.google.cloud.workloadmanager.v1;

// [START workloadmanager_v1_workloadmanager_evaluation_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.workloadmanager.v1.EvaluationName;
import com.google.cloud.workloadmanager.v1.WorkloadManagerClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class DeleteEvaluation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String evaluationId = "example-evaluation_id";
    deleteEvaluation(projectId, locationId, evaluationId);
  }

  public static void deleteEvaluation(String projectId, String locationId, String evaluationId)
      throws Exception {
    try (WorkloadManagerClient client = WorkloadManagerClient.create()) {
      String name = EvaluationName.of(projectId, locationId, evaluationId).toString();

      // DeleteEvaluation is a long-running operation; block until completion.
      client.deleteEvaluationAsync(name).get();
      System.out.println("Deleted evaluation: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the evaluation exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteEvaluation request failed for evaluation %s in project %s and location %s: %s",
              evaluationId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: DeleteEvaluation operation was interrupted for evaluation %s in project %s and location %s: %s",
              evaluationId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: DeleteEvaluation operation failed for evaluation %s in project %s and location %s: %s",
              evaluationId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END workloadmanager_v1_workloadmanager_evaluation_delete]