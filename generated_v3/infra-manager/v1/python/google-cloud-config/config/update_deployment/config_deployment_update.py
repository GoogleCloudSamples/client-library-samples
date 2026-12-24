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

# [START infra-manager_v1_config_deployment_update]
import sys

import google.api_core.exceptions
from google.cloud import config_v1
from google.protobuf import field_mask_pb2

client = config_v1.ConfigClient()


def update_deployment(project_id: str, location_id: str, deployment_id: str) -> None:
    """Updates the labels of an Infrastructure Manager deployment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: The user-specified ID of the deployment to update.
    """
    deployment = config_v1.Deployment(
        name=f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}",
        labels={"env": "staging"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_deployment(
            deployment=deployment,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update deployment {deployment_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra-manager_v1_config_deployment_update]