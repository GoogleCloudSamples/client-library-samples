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

package com.google.cloud.migrationcenter.v1;

// [START migrationcenter_v1_migrationcenter_run_import_job]
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.migrationcenter.v1.ImportJob;
import com.google.cloud.migrationcenter.v1.ImportJobName;
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.protobuf.Any;
import java.util.concurrent.TimeUnit;

public class RunImportJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String importJobId = "example-import_job_id";
    runImportJob(projectId, locationId, importJobId);
  }

  /** Runs a validated Migration Center import job and waits for completion. */
  public static void runImportJob(String projectId, String locationId, String importJobId)
      throws Exception {
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      String name = ImportJobName.of(projectId, locationId, importJobId).toString();

      // Wait on the underlying polling future because the service returns ImportJob
      // in the operation response while the client descriptor expects Empty.
      OperationSnapshot snapshot =
          client.runImportJobAsync(name).getPollingFuture().get(30, TimeUnit.MINUTES);
      if (snapshot.getErrorCode() != null
          && snapshot.getErrorCode().getCode() != StatusCode.Code.OK) {
        throw new IllegalStateException(
            "Import job failed ("
                + snapshot.getErrorCode().getCode()
                + "): "
                + snapshot.getErrorMessage());
      }

      if (snapshot.getResponse() instanceof Any) {
        Any responseAny = (Any) snapshot.getResponse();
        if (responseAny.is(ImportJob.class)) {
          ImportJob importJob = responseAny.unpack(ImportJob.class);
          System.out.printf("Resource ID: %s%n", importJob.getName());
          System.out.printf("Display Name: %s%n", importJob.getDisplayName());
          System.out.printf("State: %s%n", importJob.getState());
          return;
        }
      }
      System.out.printf("Import job completed successfully: %s%n", name);
    }
  }
}
// [END migrationcenter_v1_migrationcenter_run_import_job]