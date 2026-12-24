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

# [START cloudasset_v1_assetservice_savedquery_delete]
import sys

import google.api_core.exceptions
from google.cloud import asset_v1

client = asset_v1.AssetServiceClient()


def delete_saved_query(project_id: str, saved_query_id: str) -> None:
    """Deletes an existing saved query in Cloud Asset Inventory.

    Args:
        project_id: The Google Cloud project ID hosting the saved query.
        saved_query_id: The identifier of the saved query to delete.
    """
    name = f"projects/{project_id}/savedQueries/{saved_query_id}"

    try:
        client.delete_saved_query(name=name)
        print(f"Deleted saved query: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete saved query {saved_query_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END cloudasset_v1_assetservice_savedquery_delete]