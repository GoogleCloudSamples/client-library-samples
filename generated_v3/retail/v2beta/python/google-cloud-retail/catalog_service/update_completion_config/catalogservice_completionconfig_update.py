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

# [START retail_v2beta_catalogservice_completionconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2beta
from google.protobuf import field_mask_pb2

client = retail_v2beta.CatalogServiceClient()


def update_completion_config(
    project_id: str, location_id: str, catalog_id: str
) -> None:
    """Use the update_completion_config method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, such as 'global'.
        catalog_id: The catalog ID, such as 'default_catalog'.
    """
    completion_config = retail_v2beta.CompletionConfig(
        name=f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/completionConfig",
        min_prefix_length=2,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["min_prefix_length"])

    try:
        response = client.update_completion_config(
            completion_config=completion_config,
            update_mask=update_mask,
        )
        print(f"Updated completion config: {response.name}")
        print(f"Minimum prefix length: {response.min_prefix_length}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateCompletionConfig request failed for catalog {catalog_id} "
            f"in project {project_id} at location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2beta_catalogservice_completionconfig_update]