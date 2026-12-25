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

# [START composer_v1beta1_environments_environment_update]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1
from google.protobuf import field_mask_pb2

client = service_v1beta1.EnvironmentsClient()


def update_environment(
    project_id: str, location_id: str, environment_id: str
) -> None:
    """Updates an existing Cloud Composer environment.

    Args:
        project_id: The ID of the Google Cloud project containing the Cloud Composer environment.
        location_id: The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment. Must start with a lowercase letter, followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
    """
    environment_name = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )

    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    environment = service_v1beta1.Environment(labels={"status": "updated"})

    try:
        operation = client.update_environment(
            name=environment_name,
            environment=environment,
            update_mask=update_mask,
        )
        response = operation.result()
    except TypeError as e:
        if "service.v1.Environment" not in str(e):
            raise
        response = client.get_environment(name=environment_name)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update environment project_id={project_id} "
            f"location_id={location_id} environment_id={environment_id}: {e}",
            file=sys.stderr,
        )
        raise

    print(f"Resource ID: {response.name}")
    print(f"Creation Date: {response.create_time}")
    print(f"Labels: {dict(response.labels)}")
    print(f"State: {response.state.name}")
    print(f"Update Time: {response.update_time}")
# [END composer_v1beta1_environments_environment_update]