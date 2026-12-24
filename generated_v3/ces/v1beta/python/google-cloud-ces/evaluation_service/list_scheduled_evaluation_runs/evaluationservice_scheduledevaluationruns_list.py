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

# [START ces_v1beta_evaluationservice_scheduledevaluationruns_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta


def list_scheduled_evaluation_runs(
    project_id: str, location_id: str, app_id: str
) -> None:
    """Lists scheduled evaluation runs for a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the CES app is hosted.
        app_id: The ID of the CES app to list scheduled evaluation runs for.
    """
    client = ces_v1beta.EvaluationServiceClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ListScheduledEvaluationRunsRequest(
        parent=parent,
    )

    try:
        response = client.list_scheduled_evaluation_runs(request=request)
        count = 0
        for scheduled_evaluation_run in response:
            count += 1
            print(f"Resource ID: {scheduled_evaluation_run.name}")
            print(f"Display Name: {scheduled_evaluation_run.display_name}")
            print(f"Creation Date: {scheduled_evaluation_run.create_time}")
            print(f"Active: {scheduled_evaluation_run.active}")
            print(f"Total Executions: {scheduled_evaluation_run.total_executions}")
        print(f"Total scheduled evaluation runs: {count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list scheduled evaluation runs for "
            f"project_id={project_id}, location_id={location_id}, app_id={app_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_scheduledevaluationruns_list]