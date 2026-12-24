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

# [START workloadmanager_v1_workloadmanager_execution_get]
import sys

import google.api_core.exceptions
from google.cloud import workloadmanager_v1

client = workloadmanager_v1.WorkloadManagerClient()


def get_execution(
    project_id: str, location_id: str, evaluation_id: str, execution_id: str
) -> None:
    """Retrieves an existing Workload Manager execution.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the evaluation (for example, 'us-central1').
        evaluation_id: The identifier of the Evaluation. Sourced from an existing evaluation.
        execution_id: The identifier of the Execution. Sourced from an existing execution.
    """
    name = f"projects/{project_id}/locations/{location_id}/evaluations/{evaluation_id}/executions/{execution_id}"

    request = workloadmanager_v1.GetExecutionRequest(
        name=name,
    )

    try:
        response = client.get_execution(request=request)
        print(f"Execution name: {response.name}")
        print(f"Execution state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get execution {execution_id} for evaluation {evaluation_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END workloadmanager_v1_workloadmanager_execution_get]