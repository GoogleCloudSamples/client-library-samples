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

# [START dataplex_v1_catalogservice_entry_update]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1
from google.protobuf import field_mask_pb2

client = dataplex_v1.CatalogServiceClient()


def update_entry(
    project_id: str,
    location_id: str,
    entry_group_id: str,
    entry_id: str,
) -> None:
    """Updates an existing entry in the Dataplex Catalog.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        entry_group_id: The ID of the EntryGroup containing the entry. Sourced
          from an existing EntryGroup.
        entry_id: The ID of the entry to update. Sourced from an existing Entry.
    """
    entry_name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/entryGroups/{entry_group_id}/entries/{entry_id}"
    )

    entry = dataplex_v1.Entry(
        name=entry_name,
        entry_source=dataplex_v1.EntrySource(
            description="Updated description for the catalog entry."
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["entry_source.description"])

    try:
        response = client.update_entry(entry=entry, update_mask=update_mask)
        print(f"Updated entry: {response.name}")
    except google.api_core.exceptions.NotFound as err:
        print(
            f"Error: Check that the resource exists and the ID is correct: {err}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"Error: UpdateEntry request failed for entry {entry_id} in entry "
            f"group {entry_group_id}, project {project_id}, location "
            f"{location_id}: {err}",
            file=sys.stderr,
        )
# [END dataplex_v1_catalogservice_entry_update]