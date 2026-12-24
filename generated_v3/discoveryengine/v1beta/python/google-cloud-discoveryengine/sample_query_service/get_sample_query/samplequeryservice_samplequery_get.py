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

# [START discoveryengine_v1beta_samplequeryservice_samplequery_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.SampleQueryServiceClient()


def get_sample_query(
    project_id: str,
    location_id: str,
    sample_query_set_id: str,
    sample_query_id: str,
) -> None:
    """Retrieves a sample query resource from a sample query set.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id')
        location_id: The Google Cloud region where the service is located (for
          example, 'global')
        sample_query_set_id: ID of the SampleQuerySet (for example,
          'example-samplequeryset-id')
        sample_query_id: ID of the SampleQuery (for example,
          'example-samplequery-id')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"sampleQuerySets/{sample_query_set_id}/sampleQueries/{sample_query_id}"
    )

    request = discoveryengine_v1beta.GetSampleQueryRequest(name=name)

    try:
        response = client.get_sample_query(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        if response.query_entry:
            print(f"Query: {response.query_entry.query}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get sample query {sample_query_id} in "
            f"sample query set {sample_query_set_id} "
            f"(project={project_id}, location={location_id}): {exc.message}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1beta_samplequeryservice_samplequery_get]