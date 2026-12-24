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

# [START dataplex_v1_catalogservice_metadatafeed_create]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1


def create_metadata_feed(
    location_id: str,
    metadata_feed_id: str,
    project_id: str,
    pubsub_topic_id: str,
) -> None:
    """Creates a metadata feed in Dataplex Catalog.

    Args:
        location_id: The Google Cloud region or location ID (for example, 'us-central1').
        metadata_feed_id: The ID of the metadata feed to create. Must be unique within the parent location.
        project_id: The Google Cloud project ID.
        pubsub_topic_id: The ID of the Pub/Sub topic to receive metadata feed notifications.
    """
    client = dataplex_v1.CatalogServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    metadata_feed = dataplex_v1.MetadataFeed(
        pubsub_topic=f"projects/{project_id}/topics/{pubsub_topic_id}",
        scope=dataplex_v1.MetadataFeed.Scope(
            projects=[f"projects/{project_id}"]
        ),
    )

    try:
        operation = client.create_metadata_feed(
            parent=parent,
            metadata_feed_id=metadata_feed_id,
            metadata_feed=metadata_feed,
        )
        response = operation.result()
        print(f"Created metadata feed: {response.name}")
        print(f"Pub/Sub topic: {response.pubsub_topic}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create metadata feed {metadata_feed_id} in {parent}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_catalogservice_metadatafeed_create]