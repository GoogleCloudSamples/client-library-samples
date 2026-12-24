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

# [START parametermanager_v1_parametermanager_parameter_create]
import sys

import google.api_core.exceptions
from google.cloud import parametermanager_v1


def create_parameter(project_id: str, location_id: str, parameter_id: str) -> None:
    """Create a new parameter resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location for the Parameter (for example, 'global' or 'us-central1').
        parameter_id: The caller-chosen ID of the Parameter resource to create (for example, 'example-parameter-id'). Must start with a letter and contain only lowercase letters, digits, or hyphens.
    """
    client_options = (
        {"api_endpoint": f"parametermanager.{location_id}.rep.googleapis.com"}
        if location_id and location_id != "global"
        else None
    )
    client = parametermanager_v1.ParameterManagerClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}"
    parameter = parametermanager_v1.Parameter(
        format=parametermanager_v1.ParameterFormat.UNFORMATTED,
    )

    try:
        response = client.create_parameter(
            parent=parent,
            parameter_id=parameter_id,
            parameter=parameter,
        )
        print(f"Created parameter: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Format: {response.format}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create parameter {parameter_id} in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END parametermanager_v1_parametermanager_parameter_create]