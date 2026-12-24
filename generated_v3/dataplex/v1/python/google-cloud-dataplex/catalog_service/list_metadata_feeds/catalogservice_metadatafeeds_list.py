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

# [START dataplex_v1_catalogservice_metadatafeeds_list]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.CatalogServiceClient()


def list_metadata_feeds(location_id: str, project_id: str) -> None:
    """Lists metadata feeds in a Google Cloud project and location.

    Args:
        location_id: The Google Cloud region where the metadata feeds are located (for example, 'us-central1').
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = dataplex_v1.ListMetadataFeedsRequest(parent=parent)

    try:
        response = client.list_metadata_feeds(request=request)
        for feed in response:
            print(f"Feed name: {feed.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list metadata feeds for project_id={project_id}, location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_catalogservice_metadatafeeds_list]