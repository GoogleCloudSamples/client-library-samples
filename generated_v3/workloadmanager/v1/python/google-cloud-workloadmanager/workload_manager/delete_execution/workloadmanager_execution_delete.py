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

# [START workloadmanager_v1_workloadmanager_execution_delete]
import sys

import google.api_core.exceptions
from google.cloud import workloadmanager_v1

client = workloadmanager_v1.WorkloadManagerClient()


def delete_execution(
    project_id: str, location_id: str, evaluation_id: str, execution_id: str
) -> None:
    """Deletes an execution of a Workload Manager evaluation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region.
        evaluation_id: The caller-specified identifier of the parent Evaluation.
        execution_id: The identifier of the execution to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"evaluations/{evaluation_id}/executions/{execution_id}"
    )

    try:
        operation = client.delete_execution(name=name)
        operation.result()
        print(f"Deleted execution: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: DeleteExecution request failed for execution {execution_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )


# [END workloadmanager_v1_workloadmanager_execution_delete]