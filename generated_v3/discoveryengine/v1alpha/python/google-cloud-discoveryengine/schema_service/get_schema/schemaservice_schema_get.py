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

# [START discoveryengine_v1alpha_schemaservice_schema_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SchemaServiceClient()


def get_schema(
    project_id: str, location_id: str, data_store_id: str, schema_id: str
) -> None:
    """Retrieves a schema from a DataStore.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the DataStore and Schema (for example, 'global').
        data_store_id: The ID of the existing DataStore (for example, 'example-data-store').
        schema_id: The ID of the Schema to retrieve (for example, 'default_schema'). Conforms to RFC-1034 with a limit of 63 characters.
    """
    name = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}/schemas/{schema_id}"

    request = discoveryengine_v1alpha.GetSchemaRequest(name=name)

    try:
        response = client.get_schema(request=request)
        print(f"Schema name: {response.name}")
        if response.struct_schema:
            print(f"Struct schema: {response.struct_schema}")
        elif response.json_schema:
            print(f"JSON schema: {response.json_schema}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get schema {schema_id} in data store {data_store_id} "
            f"(project_id={project_id}, location_id={location_id}): {e.message}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_schemaservice_schema_get]