# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START dataform_v1beta1_dataform_repositorylongrunning_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1
from google.protobuf import empty_pb2


def delete_repository_long_running(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Deletes a Dataform repository using a long-running operation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the repository is located.
        repository_id: The ID of the Dataform repository to delete.
    """
    client = dataform_v1beta1.DataformClient()

    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    force = True

    try:
        request = dataform_v1beta1.DeleteRepositoryLongRunningRequest(
            name=name,
            force=force,
        )
        operation = client.delete_repository_long_running(request=request)
        # The service returns google.protobuf.Empty upon completion; override result_type
        # to ensure the operation result unpacks without a type mismatch error.
        operation._result_type = empty_pb2.Empty
        operation.result()
        print(f"Deleted repository: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteRepositoryLongRunning operation failed for repository {repository_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_repositorylongrunning_delete]