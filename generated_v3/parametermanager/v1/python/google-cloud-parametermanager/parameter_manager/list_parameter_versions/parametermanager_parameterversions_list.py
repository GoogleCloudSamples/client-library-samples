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

# [START parametermanager_v1_parametermanager_parameterversions_list]
import sys

import google.api_core.exceptions
from google.cloud import parametermanager_v1

client = parametermanager_v1.ParameterManagerClient()


def list_parameter_versions(project_id: str, location_id: str, parameter_id: str) -> None:
    """Use the list_parameter_versions method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the Parameter is located.
        parameter_id: ID of the Parameter.
    """
    parent = f"projects/{project_id}/locations/{location_id}/parameters/{parameter_id}"

    try:
        request = parametermanager_v1.ListParameterVersionsRequest(parent=parent)
        page_result = client.list_parameter_versions(request=request)

        for version in page_result:
            print(f"Parameter version: {version.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parameter exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListParameterVersions request failed for parameter {parameter_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END parametermanager_v1_parametermanager_parameterversions_list]