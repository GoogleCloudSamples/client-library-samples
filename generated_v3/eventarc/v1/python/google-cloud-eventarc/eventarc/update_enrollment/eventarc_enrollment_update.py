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

# [START eventarc_v1_eventarc_enrollment_update]
import sys

import google.api_core.exceptions
from google.cloud import eventarc_v1
from google.protobuf import field_mask_pb2

client = eventarc_v1.EventarcClient()


def update_enrollment(project_id: str, location_id: str, enrollment_id: str) -> None:
    """Update the display name of an existing Eventarc enrollment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the enrollment is located.
        enrollment_id: The caller-chosen ID of the existing Enrollment resource.
    """
    enrollment = eventarc_v1.Enrollment(
        name=f"projects/{project_id}/locations/{location_id}/enrollments/{enrollment_id}",
        display_name="Updated Example Enrollment",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_enrollment(
            enrollment=enrollment,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated enrollment: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"Destination: {response.destination}")
        print(f"Message bus: {response.message_bus}")
        print(f"Update time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update enrollment {enrollment_id} in "
            f"project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END eventarc_v1_eventarc_enrollment_update]