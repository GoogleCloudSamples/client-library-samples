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

# [START ces_v1beta_evaluationservice_evaluationdatasets_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta


def list_evaluation_datasets(project_id: str, location_id: str, app_id: str) -> None:
    """Lists evaluation datasets for an application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        app_id: The ID of the CES App.
    """
    client = ces_v1beta.EvaluationServiceClient(transport="rest")
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ListEvaluationDatasetsRequest(
        parent=parent,
    )

    try:
        response = client.list_evaluation_datasets(request=request)
        for dataset in response:
            print(f"Dataset name: {dataset.name}")
            print(f"Display name: {dataset.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list evaluation datasets for project={project_id}, location={location_id}, app={app_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_evaluationservice_evaluationdatasets_list]