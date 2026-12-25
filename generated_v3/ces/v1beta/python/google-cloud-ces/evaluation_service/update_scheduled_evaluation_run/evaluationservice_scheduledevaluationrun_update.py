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

# [START ces_v1beta_evaluationservice_scheduledevaluationrun_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta
from google.protobuf import field_mask_pb2


def update_scheduled_evaluation_run(
    project_id: str,
    location_id: str,
    app_id: str,
    scheduled_evaluation_run_id: str,
) -> None:
    """Updates the description of an existing scheduled evaluation run.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region hosting the app.
        app_id: The identifier of the CES App.
        scheduled_evaluation_run_id: The identifier of the scheduled evaluation
          run to update.
    """
    client = ces_v1beta.EvaluationServiceClient(transport="rest")

    resource_name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
        f"/scheduledEvaluationRuns/{scheduled_evaluation_run_id}"
    )

    scheduled_evaluation_run = ces_v1beta.ScheduledEvaluationRun(
        name=resource_name,
        description="Updated scheduled evaluation run description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_scheduled_evaluation_run(
            scheduled_evaluation_run=scheduled_evaluation_run,
            update_mask=update_mask,
        )
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as exception:
        print(
            f"error: failed to update scheduled evaluation run "
            f"(project_id={project_id}, location_id={location_id}, "
            f"app_id={app_id}, scheduled_evaluation_run_id={scheduled_evaluation_run_id}): "
            f"{exception}",
            file=sys.stderr,
        )
        raise


# [END ces_v1beta_evaluationservice_scheduledevaluationrun_update]