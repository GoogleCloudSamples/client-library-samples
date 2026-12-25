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

# [START ces_v1beta_evaluationservice_evaluationrun_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta


def delete_evaluation_run(
    project_id: str, location_id: str, app_id: str, evaluation_run_id: str
) -> None:
    """Deletes an evaluation run in Customer Engagement Suite.

    Args:
        project_id: Google Cloud project ID hosting the CES app.
        location_id: Google Cloud region where the CES app is deployed.
        app_id: ID of an existing CES app.
        evaluation_run_id: Server-generated identifier of the evaluation run to
          delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
        f"/evaluationRuns/{evaluation_run_id}"
    )

    client = ces_v1beta.EvaluationServiceClient(transport="rest")

    request = ces_v1beta.DeleteEvaluationRunRequest(name=name)

    try:
        operation = client.delete_evaluation_run(request=request)
        operation.result()
        print(f"Deleted evaluation run: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete evaluation run {evaluation_run_id} in "
            f"project={project_id} location={location_id} app={app_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END ces_v1beta_evaluationservice_evaluationrun_delete]