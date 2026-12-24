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

# [START modelarmor_v1beta_modelarmor_template_update]
import sys

import google.api_core.client_options
import google.api_core.exceptions
from google.cloud import modelarmor_v1beta
from google.protobuf import field_mask_pb2


def update_template(project_id: str, location_id: str, template_id: str) -> None:
    """Updates an existing Model Armor template.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the template (for example, 'us-central1').
        template_id: The identifier of the existing Model Armor template to update.
    """
    client_options = google.api_core.client_options.ClientOptions(
        api_endpoint=f"modelarmor.{location_id}.rep.googleapis.com"
    )
    client = modelarmor_v1beta.ModelArmorClient(client_options=client_options)

    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    template = modelarmor_v1beta.Template(
        name=f"projects/{project_id}/locations/{location_id}/templates/{template_id}",
        labels={"env": "test"},
    )

    try:
        response = client.update_template(
            template=template,
            update_mask=update_mask,
        )
        print(f"Template name: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"Update time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update template {template_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END modelarmor_v1beta_modelarmor_template_update]