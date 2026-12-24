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

# [START eventarc_v1_eventarc_googleapisource_update]
import sys

import google.api_core.exceptions
from google.cloud import eventarc_v1
from google.protobuf import field_mask_pb2

client = eventarc_v1.EventarcClient()


def update_google_api_source(
    project_id: str, location_id: str, google_api_source_id: str
) -> None:
    """Update a Google API source display name in Eventarc.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the resource.
        google_api_source_id: The identifier of the GoogleApiSource to update.
    """
    google_api_source = eventarc_v1.GoogleApiSource(
        name=f"projects/{project_id}/locations/{location_id}/googleApiSources/{google_api_source_id}",
        display_name="Updated Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        operation = client.update_google_api_source(
            google_api_source=google_api_source,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated Google API source: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the Google API source exists and the identifier is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateGoogleApiSource request failed for Google API source "
            f"{google_api_source_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END eventarc_v1_eventarc_googleapisource_update]