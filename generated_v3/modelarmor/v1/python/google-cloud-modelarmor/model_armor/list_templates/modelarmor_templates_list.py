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

# [START modelarmor_v1_modelarmor_templates_list]
import sys

import google.api_core.exceptions
from google.api_core.client_options import ClientOptions
from google.cloud import modelarmor_v1


def list_templates(project_id: str, location_id: str) -> None:
    """List Model Armor templates in a specific project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID where templates reside (for example, 'us-central1').
    """
    client_options = ClientOptions(
        api_endpoint=f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1.ModelArmorClient(client_options=client_options)
    parent = f"projects/{project_id}/locations/{location_id}"

    request = modelarmor_v1.ListTemplatesRequest(
        parent=parent,
    )

    try:
        response = client.list_templates(request=request)
        for template in response:
            print(f"Template name: {template.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list templates in project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END modelarmor_v1_modelarmor_templates_list]