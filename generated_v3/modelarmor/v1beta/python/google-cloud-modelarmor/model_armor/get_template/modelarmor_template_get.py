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

# [START modelarmor_v1beta_modelarmor_template_get]
import sys

from google.api_core import client_options
import google.api_core.exceptions
from google.cloud import modelarmor_v1beta


def get_template(project_id: str, location_id: str, template_id: str) -> None:
    """Retrieves an existing Model Armor template.

    Args:
        project_id: The Google Cloud project ID where the Model Armor template is hosted.
        location_id: The location ID (such as 'global' or 'us-central1') where the template resides.
        template_id: The resource ID of the Model Armor template to retrieve.
    """
    api_endpoint = (
        "modelarmor.googleapis.com"
        if location_id == "global"
        else f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1beta.ModelArmorClient(
        client_options=client_options.ClientOptions(api_endpoint=api_endpoint)
    )
    name = f"projects/{project_id}/locations/{location_id}/templates/{template_id}"

    request = modelarmor_v1beta.GetTemplateRequest(
        name=name,
    )

    try:
        response = client.get_template(request=request)
        print(f"Template Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get Model Armor template {template_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END modelarmor_v1beta_modelarmor_template_get]