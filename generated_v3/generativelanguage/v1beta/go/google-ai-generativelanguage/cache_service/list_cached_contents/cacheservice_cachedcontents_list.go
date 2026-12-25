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

// [START generativelanguage_v1beta_cacheservice_cachedcontents_list]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1beta"
	generativelanguagepb "cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
	"google.golang.org/api/iterator"
)

// listCachedContents lists cached contents using the CacheService client.
func listCachedContents(ctx context.Context, w io.Writer) error {
	client, err := generativelanguage.NewCacheClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CacheClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.ListCachedContentsRequest{
		PageSize: 10,
	}

	it := client.ListCachedContents(ctx, req)
	for {
		cachedContent, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing cached contents: %w", err)
		}
		fmt.Fprintf(w, "Cached content: %s\n", cachedContent.GetName())
	}

	return nil
}

// [END generativelanguage_v1beta_cacheservice_cachedcontents_list]