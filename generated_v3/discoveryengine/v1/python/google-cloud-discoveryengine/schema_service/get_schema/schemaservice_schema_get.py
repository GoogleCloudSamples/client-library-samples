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

# [START discoveryengine_v1_schemaservice_schema_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.SchemaServiceClient()


def get_schema(
    project_id: str, location_id: str, data_store_id: str, schema_id: str
) -> None:
    """Retrieves a schema resource from Discovery Engine.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud region where the service is located (for
            example, 'global').
        data_store_id: ID of the DataStore (for example, 'example-datastore-id').
        schema_id: ID of the Schema (for example, 'example-schema-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/schemas/{schema_id}"
    )

    request = discoveryengine_v1.GetSchemaRequest(name=name)

    try:
        response = client.get_schema(request=request)
        print(f"Retrieved schema: {response.name}")
        print(f"Schema definition: {response.struct_schema or response.json_schema}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get schema {schema_id} in data store "
            f"{data_store_id} (project={project_id}, location={location_id}): "
            f"{error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_schemaservice_schema_get]