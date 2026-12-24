// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START discoveryengine_v1_sitesearchengineservice_fetch_sitemaps]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// fetchSitemaps fetches sitemaps associated with a site search engine.
func fetchSitemaps(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/siteSearchEngine", projectID, locationID, dataStoreID)

	client, err := discoveryengine.NewSiteSearchEngineClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSiteSearchEngineClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.FetchSitemapsRequest{
		Parent: parent,
	}

	resp, err := client.FetchSitemaps(ctx, req)
	if err != nil {
		return fmt.Errorf("FetchSitemaps failed: %w", err)
	}

	fmt.Fprintf(w, "Fetched %d sitemaps for %s\n", len(resp.GetSitemapsMetadata()), parent)
	for _, sm := range resp.GetSitemapsMetadata() {
		fmt.Fprintf(w, "Sitemap URI: %s\n", sm.GetSitemap().GetUri())
	}

	return nil
}

// [END discoveryengine_v1_sitesearchengineservice_fetch_sitemaps]