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

# [START discoveryengine_v1beta_schemaservice_schema_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.SchemaServiceClient()


def update_schema(
    project_id: str, location_id: str, data_store_id: str, schema_id: str
) -> None:
    """Updates an existing schema in a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID, such as 'global'.
        data_store_id: The ID of the DataStore containing the schema.
        schema_id: The ID of the Schema to update.
    """
    try:
        schema_name = (
            f"projects/{project_id}/locations/{location_id}/"
            f"dataStores/{data_store_id}/schemas/{schema_id}"
        )

        # Fetch the existing schema configuration for full replacement.
        schema = client.get_schema(name=schema_name)
        schema.json_schema = (
            '{"$schema": "https://json-schema.org/draft/2020-12/schema", '
            '"type": "object", '
            '"properties": {"title": {"type": "string"}}}'
        )

        request = discoveryengine_v1beta.UpdateSchemaRequest(schema=schema)

        # The update operation runs asynchronously.
        operation = client.update_schema(request=request)
        response = operation.result()

        print(f"Updated schema: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update schema {schema_id} in data store "
            f"{data_store_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_schemaservice_schema_update]