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

# [START dataplex_v1_catalogservice_lookup_entry_links]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.CatalogServiceClient()


def lookup_entry_links(
    location_id: str, entry_group_id: str, entry_id: str, project_id: str
) -> None:
    """Looks up entry links associated with a Dataplex entry.

    Args:
        location_id: The Google Cloud region or location for the request (for example, 'us-central1').
        entry_group_id: The caller-chosen identifier of the entry group containing the entry.
        entry_id: The caller-chosen identifier of the entry to look up links for.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}"
    entry = f"projects/{project_id}/locations/{location_id}/entryGroups/{entry_group_id}/entries/{entry_id}"

    request = dataplex_v1.LookupEntryLinksRequest(
        name=name,
        entry=entry,
    )

    try:
        response = client.lookup_entry_links(request=request)
        count = 0
        for entry_link in response:
            print(f"Entry link name: {entry_link.name}")
            count += 1
        print(f"Total entry links found: {count}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the entry and location exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: LookupEntryLinks request failed for entry '{entry_id}' in entry group '{entry_group_id}', location '{location_id}', project '{project_id}': {e}",
            file=sys.stderr,
        )
# [END dataplex_v1_catalogservice_lookup_entry_links]