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

# [START ces_v1beta_evaluationservice_scheduledevaluationrun_create]
from datetime import datetime, timedelta, timezone
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta
from google.protobuf import timestamp_pb2

client = ces_v1beta.EvaluationServiceClient()


def create_scheduled_evaluation_run(
    project_id: str,
    location_id: str,
    app_id: str,
    scheduled_evaluation_run_id: str,
) -> None:
    """Creates a scheduled evaluation run for an app.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        app_id: The ID of the CES App to schedule the evaluation run for.
        scheduled_evaluation_run_id: The ID to use for the scheduled evaluation run, which becomes the final component of the resource name. If empty, the server automatically assigns an ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    start_time = timestamp_pb2.Timestamp()
    start_time.FromDatetime(datetime.now(timezone.utc) + timedelta(days=1))

    scheduling_config = ces_v1beta.ScheduledEvaluationRun.SchedulingConfig(
        frequency=ces_v1beta.ScheduledEvaluationRun.SchedulingConfig.Frequency.DAILY,
        start_time=start_time,
    )

    evaluation_request = ces_v1beta.RunEvaluationRequest(
        app=parent,
    )

    scheduled_evaluation_run = ces_v1beta.ScheduledEvaluationRun(
        display_name="example-daily-eval-run",
        request=evaluation_request,
        scheduling_config=scheduling_config,
    )

    try:
        response = client.create_scheduled_evaluation_run(
            parent=parent,
            scheduled_evaluation_run_id=scheduled_evaluation_run_id,
            scheduled_evaluation_run=scheduled_evaluation_run,
        )
        print(f"Created scheduled evaluation run: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Active: {response.active}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create scheduled evaluation run {scheduled_evaluation_run_id} "
            f"in project {project_id}, location {location_id}, app {app_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_scheduledevaluationrun_create]