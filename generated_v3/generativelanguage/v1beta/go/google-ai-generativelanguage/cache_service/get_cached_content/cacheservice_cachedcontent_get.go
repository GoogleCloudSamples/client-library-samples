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

// [START generativelanguage_v1beta_cacheservice_cachedcontent_get]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/ai/generativelanguage/apiv1beta"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
)

// Use the GetCachedContent method.
func getCachedContent(ctx context.Context, w io.Writer, cachedContentID string) error {
	name := fmt.Sprintf("cachedContents/%s", cachedContentID)

	client, err := generativelanguage.NewCacheClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CacheClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.GetCachedContentRequest{
		Name: name,
	}

	cachedContent, err := client.GetCachedContent(ctx, req)
	if err != nil {
		return fmt.Errorf("getting cached content %q: %w", cachedContentID, err)
	}

	fmt.Fprintf(w, "Retrieved cached content: %s\n", cachedContent.GetName())
	fmt.Fprintf(w, "Model: %s\n", cachedContent.GetModel())
	fmt.Fprintf(w, "Expiration: %s\n", cachedContent.GetExpireTime().AsTime())

	return nil
}

// [END generativelanguage_v1beta_cacheservice_cachedcontent_get]