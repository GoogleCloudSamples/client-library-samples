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

# [START containeranalysis_v1_grafeas_occurrences_list]
import sys

import google.api_core.exceptions
from google.cloud.devtools import containeranalysis_v1
from grafeas import grafeas_v1


def list_occurrences(project_id: str) -> None:
    """Lists occurrences for a project.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
    """
    client = containeranalysis_v1.ContainerAnalysisClient()
    grafeas_client: grafeas_v1.GrafeasClient = client.get_grafeas_client()
    parent = f"projects/{project_id}"

    try:
        response = grafeas_client.list_occurrences(parent=parent)
        for occurrence in response:
            print(f"Occurrence: {occurrence.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list occurrences for project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END containeranalysis_v1_grafeas_occurrences_list]