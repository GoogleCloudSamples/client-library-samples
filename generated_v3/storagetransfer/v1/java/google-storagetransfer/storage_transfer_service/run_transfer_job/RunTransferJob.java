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

package com.google.storagetransfer.v1.proto;

// [START storagetransfer_proto_storagetransferservice_run_transfer_job]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.RunTransferJobRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RunTransferJob {

  public static void main(String[] args) throws Exception {
    // The ID of the Google Cloud project that owns the transfer job
    String projectId = "example-project-id";
    // The resource name of the transfer job to run, formatted as 'transferJobs/{job_id}'
    String jobName = "transferJobs/example-job-id";

    runTransferJob(projectId, jobName);
  }

  public static void runTransferJob(String projectId, String jobName) throws Exception {
    // Initialize the client using Application Default Credentials
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      RunTransferJobRequest request =
          RunTransferJobRequest.newBuilder()
              .setProjectId(projectId)
              .setJobName(jobName)
              .build();

      // Trigger the transfer job run as a long-running operation
      OperationFuture<?, ?> future = client.runTransferJobAsync(request);
      System.out.println("Transfer job triggered. Operation: " + future.getName());

      // Wait for the transfer job execution to complete
      future.get();
      System.out.println("Transfer job completed successfully for job: " + jobName);
    } catch (ApiException e) {
      System.err.println(
          "Error: RunTransferJob request failed for job "
              + jobName
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: RunTransferJob operation failed for job "
              + jobName
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: RunTransferJob operation interrupted for job "
              + jobName
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create StorageTransferServiceClient: " + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_run_transfer_job]