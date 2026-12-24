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

# [START apptopology_v1_apptopology_generate_discovered_resources_topology]
import sys

from google.api_core import exceptions
from google.cloud import apptopology_v1


def generate_discovered_resources_topology(
    project_id: str, location_id: str, domain_id: str
) -> None:
    """Generates discovered resources topology for an AppTopology domain.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located. Only 'global' is supported (for example, 'global').
        domain_id: The identifier of an existing AppTopology domain (for example, 'default').
    """
    client = apptopology_v1.AppTopologyClient()

    name = f"projects/{project_id}/locations/{location_id}/discoveredResourcesTopology"
    topology_domains = [
        f"projects/{project_id}/locations/{location_id}/domains/{domain_id}"
    ]

    filter_pattern = apptopology_v1.GraphPattern(
        starting_node=apptopology_v1.NodePattern(
            alias="sw",
            label_properties_pattern=apptopology_v1.LabelPropertiesPattern(
                label_matcher_expr=(
                    "Base/apphub.googleapis.com/Service OR Base/DiscoveredService"
                ),
            ),
        ),
    )

    request = apptopology_v1.GenerateDiscoveredResourcesTopologyRequest(
        name=name,
        topology_domains=topology_domains,
        filter=filter_pattern,
    )

    try:
        response = client.generate_discovered_resources_topology(request=request)
        print(f"Generated discovered resources topology: {response}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: generate_discovered_resources_topology failed for project_id={project_id}, location_id={location_id}, domain_id={domain_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apptopology_v1_apptopology_generate_discovered_resources_topology]