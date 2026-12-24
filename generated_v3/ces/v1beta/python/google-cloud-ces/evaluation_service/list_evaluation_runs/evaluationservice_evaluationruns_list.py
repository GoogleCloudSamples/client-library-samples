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

# [START ces_v1beta_evaluationservice_evaluationruns_list]
import sys

from google.api_core import exceptions
from google.cloud import ces_v1beta


def list_evaluation_runs(project_id: str, location_id: str, app_id: str) -> None:
    """Lists evaluation runs for a Customer Engagement Suite application.

    Args:
        project_id: The Google Cloud project ID hosting the CES app.
        location_id: The Google Cloud region or location for the CES app.
        app_id: The identifier of an existing CES App whose evaluation runs
            should be listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    client = ces_v1beta.EvaluationServiceClient(transport="rest")

    request = ces_v1beta.ListEvaluationRunsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_evaluation_runs(request=request)
        found = False
        for response in page_result:
            found = True
            print(f"Evaluation Run Name: {response.name}")
            if response.display_name:
                print(f"Display Name: {response.display_name}")
            if response.create_time:
                print(f"Creation Date: {response.create_time}")
        if not found:
            print(f"No evaluation runs found for app {app_id}.")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list evaluation runs for project={project_id}, "
            f"location={location_id}, app={app_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_evaluationruns_list]