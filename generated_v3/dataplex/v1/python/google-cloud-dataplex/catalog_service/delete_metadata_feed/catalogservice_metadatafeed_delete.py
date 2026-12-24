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

# [START dataplex_v1_catalogservice_metadatafeed_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.CatalogServiceClient()


def delete_metadata_feed(
    location_id: str, metadata_feed_id: str, project_id: str
) -> None:
    """Deletes a metadata feed in Dataplex Catalog.

    Args:
        location_id: The Google Cloud region or location for the metadata feed
          (for example, 'us-central1' or 'global').
        metadata_feed_id: The ID of the metadata feed to delete.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"metadataFeeds/{metadata_feed_id}"
    )

    try:
        operation = client.delete_metadata_feed(name=name)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Deleted metadata feed: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete metadata feed {metadata_feed_id} in "
            f"project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_catalogservice_metadatafeed_delete]