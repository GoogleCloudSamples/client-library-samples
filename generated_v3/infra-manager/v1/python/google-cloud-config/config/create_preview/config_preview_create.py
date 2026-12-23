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

# [START infra_manager_v1_config_preview_create]
import sys

from google.api_core import exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def create_preview(
    project_id: str,
    location_id: str,
    preview_id: str,
    service_account_id: str,
    gcs_source: str = "gs://example-bucket/terraform-config.zip",
) -> None:
    """Creates a preview using the Infrastructure Manager API.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        preview_id: The caller-chosen ID for the preview.
        service_account_id: The identifier or email of an existing IAM service account used as execution credentials.
        gcs_source: The Cloud Storage URI of the Terraform blueprint.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    preview = config_v1.Preview(
        service_account=f"projects/{project_id}/serviceAccounts/{service_account_id}",
        terraform_blueprint=config_v1.TerraformBlueprint(
            gcs_source=gcs_source
        ),
    )

    try:
        request = config_v1.CreatePreviewRequest(
            parent=parent,
            preview=preview,
            preview_id=preview_id,
        )
        operation = client.create_preview(request=request)
        response = operation.result()
        print(f"Created preview: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"State: {response.state.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create preview {preview_id} in "
            f"projects/{project_id}/locations/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_preview_create]