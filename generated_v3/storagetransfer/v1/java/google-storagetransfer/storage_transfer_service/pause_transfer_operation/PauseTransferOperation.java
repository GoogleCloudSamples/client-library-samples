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

// [START storagetransfer_proto_storagetransferservice_pause_transfer_operation]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.storagetransfer.v1.proto.StorageTransferServiceClient;
import com.google.storagetransfer.v1.proto.TransferProto.PauseTransferOperationRequest;
import java.io.IOException;

public class PauseTransferOperation {

  public static void main(String[] args) throws Exception {
    String transferOperationId = "example-transfer_operation_id";
    if (args.length > 0) {
      transferOperationId = args[0];
    }
    pauseTransferOperation(transferOperationId);
  }

  public static void pauseTransferOperation(String transferOperationId) throws IOException {
    String name = "transferOperations/" + transferOperationId;
    try (StorageTransferServiceClient client = StorageTransferServiceClient.create()) {
      PauseTransferOperationRequest request =
          PauseTransferOperationRequest.newBuilder().setName(name).build();

      client.pauseTransferOperation(request);
      System.out.println("Paused transfer operation: " + name);
    } catch (FailedPreconditionException e) {
      if (e.getMessage() != null && e.getMessage().contains("in state SUCCESS")) {
        System.out.println("Transfer operation has already completed: " + name);
      } else {
        System.err.println(
            "Error: Ensure the transfer operation is currently running before attempting to pause: "
                + e.getMessage());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Verify that the transfer operation exists and the operation ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: PauseTransferOperation request failed for operation "
              + name
              + ": "
              + e.getMessage());
    }
  }
}
// [END storagetransfer_proto_storagetransferservice_pause_transfer_operation]