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

# [START eventarc_v1_eventarc_enrollment_delete]
import sys

import google.api_core.exceptions
from google.cloud import eventarc_v1

client = eventarc_v1.EventarcClient()


def delete_enrollment(project_id: str, location_id: str, enrollment_id: str) -> None:
    """Deletes an Eventarc enrollment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the Eventarc enrollment (for example,
          'us-central1' or 'global').
        enrollment_id: The ID of the Eventarc enrollment to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/enrollments/{enrollment_id}"

    try:
        operation = client.delete_enrollment(name=name)
        operation.result()
        print(f"Deleted enrollment: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete enrollment {enrollment_id} in "
            f"project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END eventarc_v1_eventarc_enrollment_delete]