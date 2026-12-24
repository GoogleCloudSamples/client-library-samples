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

# [START dataplex_v1_metadataservice_entity_update]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.MetadataServiceClient()


def update_entity(project_id: str, location_id: str, lake_id: str, zone_id: str, entity_id: str) -> None:
    """Update the description of an existing Dataplex entity.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dataplex lake resides.
        lake_id: The ID of the Dataplex lake.
        zone_id: The ID of the Dataplex zone.
        entity_id: The ID of the Dataplex entity to update.
    """
    try:
        entity_name = (
            f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}"
            f"/zones/{zone_id}/entities/{entity_id}"
        )

        # Retrieve the current entity to preserve required fields and etag
        get_request = dataplex_v1.GetEntityRequest(
            name=entity_name,
            view=dataplex_v1.GetEntityRequest.EntityView.FULL,
        )
        entity: dataplex_v1.Entity = client.get_entity(request=get_request)
        entity.description = "Updated description for example entity"

        request = dataplex_v1.UpdateEntityRequest(entity=entity)
        response = client.update_entity(request=request)
        print(f"Updated entity: {response.name}")
        print(f"Entity ID: {response.id}")
        print(f"Asset: {response.asset}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update Dataplex entity '{entity_id}' in zone '{zone_id}', "
            f"lake '{lake_id}', location '{location_id}', project '{project_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_metadataservice_entity_update]