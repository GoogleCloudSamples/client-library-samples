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

# [START apphub_v1_apphub_service_update]
import sys

import google.api_core.exceptions
from google.cloud import apphub_v1
from google.protobuf import field_mask_pb2

client = apphub_v1.AppHubClient()


def update_service(
    project_id: str, location_id: str, application_id: str, service_id: str
) -> None:
    """Updates an existing Service in App Hub.

    Args:
        project_id: The Google Cloud project ID where the App Hub application resides.
        location_id: The Google Cloud location (region) of the App Hub application (for example, 'us-central1').
        application_id: The identifier of the parent App Hub Application.
        service_id: The identifier of the App Hub Service to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    service = apphub_v1.Service(
        name=(
            f"projects/{project_id}/locations/{location_id}"
            f"/applications/{application_id}/services/{service_id}"
        ),
        description="Updated service description",
    )

    try:
        operation = client.update_service(
            service=service,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated service: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update service {service_id} in application {application_id} "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END apphub_v1_apphub_service_update]